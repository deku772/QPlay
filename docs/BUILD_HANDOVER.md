# MiAuto 构建与发布移交文档

> 目的：任何接手的人/AI 不用再问，照此文档从零构建、签名、发布。
> 最后更新：2026-12-02（v0.3.12，versionCode 66）

## 1. 环境与网络约定

| 角色 | 地址 | 说明 |
|------|------|------|
| 工作机（本仓库所在） | `192.168.5.7`（WLAN，DHCP） | Windows + Git Bash |
| 编译机 | `ssh 13594@192.168.5.2`（**13594 是用户名不是端口**，默认 22） | Windows（mysa-max\13594），远程 shell 是 cmd |
| 真机（测试手机 OnePlus PLK110） | `192.168.5.6`，adb `connect 192.168.5.6:5555` | 也支持 USB |
| 网关 | `192.168.5.1` | **编译/推真机前先确认网段是 192.168.5.x**，不是就提示用户切网 |

- 旧网段 `192.168.10.x` 已废弃。
- 编译机布局：`C:\build` = 源码，`C:\Android` = SDK（build-tools 35.0.0 / android-36 / platform-tools / licenses），`C:\build\local.properties` = `sdk.dir=C:\Android`，`C:\build\key.properties` + `C:\build\headunit-release-key.jks`。
- 远程操作**用 Git Bash ssh 直跑，不要用 PowerShell**；多行远程脚本用 stdin 管道喂；Git Bash 下 adb/uiautomator 的 `/sdcard/...` 路径先 `export MSYS_NO_PATHCONV=1 MSYS2_ARG_CONV_EXCL="*"`。

## 2. 仓库结构

- 仓库根：`D:/projects/ICAR03/repos/MiAuto`，git remote `deku` = `gitee.com/deku772/MiAuto`（master）。
- `source/` = app 工程（Gradle/Kotlin DSL）；`source/app/libs/icar-sdk.dex` = ICCOA CarLink SDK dex（随仓库走）。
- `docs/releases/v<版本>.md` = 发行说明（create_release.py 会读取）。
- `releases/` = 每版 APK 的 `.sha256` 文件。
- 构建产物与日志归档在 `D:/projects/ICAR03/miauto/`：`MiAuto-<版本>.apk(+.sha256)`、`build-<版本>.log`、`_cache/`。

## 3. 签名体系（关键）

- `source/key.properties`：
  ```
  storeFile=headunit-release-key.jks   （相对 source 根，文件就在那里）
  storePassword=（在文件里，不写入任何文档/日志）
  keyAlias=（同上）
  keyPassword=（同上）
  ```
- 发布证书 SHA256：`34:64:20:0A:C2:8F:A4:ED:34:82:C3:81:43:F1:01:2D:A2:AA:B4:18:0A:E9:52:AE:DB:7B:9B:FB:FA:CB:3F:65`
- **assembleGithubRelease 自动用 key.properties 签名**，不需要手动 apksigner（注入 SDK dex 后的重新签名由构建脚本 `injectIccoaDex` 任务完成，debug 变体用 debug keystore）。
- 用户升级校验签名一致即可覆盖安装；**换 keystore = 用户必须卸载重装**，绝不能换。

## 4. 构建

```bash
cd D:/projects/ICAR03/repos/MiAuto/source
# 版本号改在 app/build.gradle.kts: versionCode（单调 +1）/ versionName
./gradlew assembleGithubRelease --no-daemon
# 产物：app/build/outputs/apk/github/release/com.miauto.app_<versionName>.apk
```

校验三件套（每次构建后必做）：

```bash
aapt2 dump badging <apk> | grep -E "package:|native-code"   # versionCode/Name、双 ABI
sha256sum <apk>
D8/dexdump 结构验证（见第 5 节）
```

## 5. SDK dex 注入与 API 26 兼容补丁（最容易翻车的部分）

构建脚本（`source/app/build.gradle.kts`，`patchSdkDex` → `rewriteWithD8` → `injectIccoaDex`）自动完成两处兼容补丁，最后统一重算 header 校验：

**一）`java.util.Base64`（0.3.9）**
- 等长字符串替换 `Ljava/util/Base64*` → `Lcom/miauto/aB64x*`，实现在 `com.miauto.aB64x`（委托 `android.util.Base64`）。
- `aB64x` 类名 6B 是等长约束，**不可改名**。

**二）`java.lang.Byte.toUnsignedInt(B)I`（0.3.13）**
- SDK 的 `AOAPreambleBuilder.encodeVersion` / `ProtocolParser.parseVersionToString` 共 4 处调用，API 24 车机 `NoSuchMethodError`。
- `redirectByteToUnsignedInt()`：**只覆写那一个 method_id 的 2 字节 class_idx**，把 `Ljava/lang/Byte;->toUnsignedInt` 重定向到 `Lcom/miauto/aB64x;->toUnsignedInt`（`aB64x` 提供 `b & 0xFF`）。4 处调用共享同一 method_id，改 1 项全覆盖。
- **绝对不能全量替换 `Ljava/lang/Byte;` 字符串**：该描述符还被 Guava `Bytes$ByteArrayAsList.get()/set()`、protobuf `ByteString$AbstractByteIterator.next()` 的 proto 签名共用，改了会污染方法声明返回类型 → ART verifier 拒载整个 dex。这是选定点改 method_id 的原因。
- 扫 SDK dex 时确认：除 `Base64` 和 `Byte.toUnsignedInt` 外，`join/parseUnsignedInt/toUnsignedLong` 等都是 Guava/Tink 自己的方法，不是 `java.lang.*`，无需处理。

**三）D8 重写（必做）**
- `rewriteWithD8`：java -cp build-tools/35.0.0/lib/d8.jar 调 `com.android.tools.r8.D8 --release --min-api 16`。
- 等长替换会打乱 string_ids 升序（`Lcom/` < `Ljava/`），ART 拒载整个 dex——**0.3.9/0.3.10 全机型打开即崩就是这个原因**。D8 重排全部 id 表并重算校验，顺带 desugar 默认接口方法（API 23 也能加载）。
- 之后追加为下一个 classesN.dex、zipalign、重签。

验证命令（结构级，只看 checksum/引用计数不够）：

```bash
D:/Android/build-tools/35.0.0/dexdump.exe classesN.dex | wc -l          # 能完整解析（损坏时只有 1 行）
# 报错 "Out-of-order string_ids" = string_ids 乱序，必须 D8 重写
grep -ao "Ljava/util/Base64" classesN.dex | wc -l                       # 必须为 0
grep -ao "aB64x" classesN.dex | wc -l                                   # 必须 >0
# 解析 method_ids：toUnsignedInt 的类必须是 Lcom/miauto/aB64x;，不能是 Ljava/lang/Byte;
# （脚本参考 _cache/verify313.py 的写法；同时确认 "Ljava/lang/Byte;" 字符串仍在）
```

历史教训汇总：
| 版本 | 崩溃 | 根因 |
|------|------|------|
| 0.3.9 | `NoClassDefFoundError: java.util.Base64` | SDK 用 API 26 类 |
| 0.3.10 | `ClassNotFoundException: IAppSurfaceStateListener`（全机型） | 等长 patch 打乱 string_ids，ART 拒载整个 dex |
| 0.3.13 | `NoSuchMethodError: Byte.toUnsignedInt`（API 24 车机） | SDK 用 API 26 方法 |

## 6. 发布到 Gitee

```bash
cd D:/projects/ICAR03/repos/MiAuto
git add -A && git commit -m "v<版本>: 摘要"
git push deku master && git tag v<版本> && git push deku v<版本>

# sha256 文件（create_release.py 要求 releases/MiAuto-<版本>.apk.sha256）
cp <apk> D:/projects/ICAR03/miauto/MiAuto-<版本>.apk
sha256sum D:/projects/ICAR03/miauto/MiAuto-<版本>.apk | awk '{print $1}' > releases/MiAuto-<版本>.apk.sha256

export GITEE_TOKEN=$(grep "gitee.com" ~/.git-credentials | head -1 | sed -E 's|^https://[^:]+:([^@]+)@.*$|\1|')
# （token = ~/.git-credentials 里 deku772@gitee.com 的密码段；不要写进任何文件）
export MIAUTO_OUT_DIR=D:/projects/ICAR03/miauto
python tools/create_release.py --repo deku772/MiAuto --version <版本>
# 脚本流程：校验 sha256 → 建 Release → 传附件；完成后再 curl 下载回读 sha256 比对
```

发行说明写在 `docs/releases/v<版本>.md`（脚本自动带上）。

## 7. 真机冒烟

```bash
adb connect 192.168.5.6:5555     # 或 USB 直连
adb install -r <apk>             # OPPO/OnePlus 首次报 Failure [-99] 是安装确认弹窗，重试即可
adb shell monkey -p com.miauto.app -c android.intent.category.LAUNCHER 1
adb shell "pidof com.miauto.app || echo DEAD"   # 进程稳定存活 = 冒烟过
```

UI 验证用 `uiautomator dump`（同样要 MSYS_NO_PATHCONV=1）。

## 8. 兼容底线（车机）

- minSdk 16 / targetSdk 36，双 ABI（arm64-v8a + armeabi-v7a，v7a 的 so 抽自 ICCOA Carlink APK）。
- 布局**禁用 API 26+ 属性**（如 `paddingHorizontal` → 用 `paddingLeft/Right`），最低目标车机 Android 7.0 (API 24)。
- 布局横竖屏两份：`layout/` 与 `layout-port/`，**改动两边都要改**（0.3.12 竖屏按钮漏改教训）。
- 32 位进程默认 2.4G Wi-Fi Direct（`IccoaManager.allow5gP2p()`），64 位维持 5G。
- SDK init 需要 API 23+，Base64 shim 需要 API 26 以下（设备信息页有兼容性结论展示）。

## 9. 崩溃反馈渠道（内置）

- 崩溃时全屏 `CrashReportActivity`（`:crash` 独立进程）直接显示堆栈，用户截图即可。
- 连续崩溃进安全模式（跳过非必需初始化）。
- 设置首页「查看设备信息」卡片 → 复制/分享设备画像 + 最近崩溃。
