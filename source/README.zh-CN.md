# MiAuto（iCAR 03 版）

**把小米 CarWith / OPPO Car+ 车联 / vivo Jovi InCar —— 任意 ICCOA CarLink 手机 —— 投到车机大屏。无线连接。**

**MiAuto 装在车机上**，把自己广播成一台支持 ICCOA CarLink 的车机，与已经开着 CarWith / Car+ / Jovi InCar 的手机配对，把手机画面镜像到车机。手机继续用它自己的地图、音乐与电话：手机侧不装任何东西，车机侧也不需要配套账号、转接盒、数据线、root 或改固件。

本版本针对 **iCAR 03 车机** 定制。连接方式、热点处理与内置热点工具都是为这台车做的，详见 [iCAR 03 专项说明](#icar-03-专项说明)。

> 以 [DiAuto Pro](https://github.com/zutaozhong-hash/DiAuto-Pro) → [DiAuto](https://github.com/shihabal3amri/DiAuto) → [Open Headunit](https://github.com/andreknieriem/open-headunit) 为基座。车机外壳、设置体系与 BYD 仪表 / HUD 输出来自这条脉络，手机侧协议已换成 ICCOA CarLink。详见[致谢与许可](#致谢与许可)。

[下载与安装](https://gitee.com/guo-zhc/MiAuto/releases) · [问题反馈](https://gitee.com/guo-zhc/MiAuto/issues) · [English](README.md)

## 当前版本

当前发布版：**`0.2.9.5`**（`versionCode 50`），`github` flavor 产物为 `com.miauto.app_0.2.9.5.apk`。

完整历史见 [`CHANGELOG.md`](CHANGELOG.md)。

### 更新内容

- **0.2.9.5 —— 修复投屏页绿色状态栏。** 投屏页改用透明系统栏主题，切走后恢复桌面皮肤色。
- **0.2.9.4 —— 首页按钮重排。** 「设置」「软件更新检测升级」「车辆主屏幕」三个主操作统一放到 IP / 连接指南卡片下方的一行等宽按钮区，不再有任何一个孤立在右上角或右半边；更新检测升级新增首页一等入口。
- **0.2.9.3 —— 内置热点工具 v1.0。** 离线工具 `com.icar03.hotspot` 新增与 MiAuto 首页一致的「打开系统热点设置」按钮，两者成为成对入口。首页布局按统一规范重排（8dp 网格、信息卡跨整行、控件高度统一）。
- **0.2.9.2 —— 首页显示车机 IP、热点提示改为建议、新增手机连接指南。** 首页显示当前 WiFi 站点 IP 与 adb 端口 `5555`。热点提示只作建议、不再阻塞连接；新增 OPPO / 通用与小米 CarWith 两条指南；连接设置页对 iCAR 03 增加警示；移除用不上的「诊断」入口。
- **0.2.9.1 / 0.2.9 —— 有线模式与投屏修复。** 拔 USB 不再卡在投屏页；所有广播出口统一门禁，有线档全程静默；新增「等待插入数据线」状态；默认 2K 分辨率 + 30/60fps 快捷档。

## iCAR 03 专项说明

本 fork 在 iCAR 03 车机上开发与实测，以下四点与这台车相关：

1. **无线投屏请选择「WiFi 直连」，不要用「车载热点」。** 目前 iCAR 03 无法无线连接车载热点，选择「车载热点」时连接设置页会给出提示，待后续更新支持。
2. **车机自己的 IP 常驻首页。** 首页卡片把当前 WiFi 站点 IP 显示为 `<ip>:5555`，直接 `adb connect <ip>:5555` 即可，无需另开工具查地址；未连 WiFi 时明确提示，不显示过期地址。
3. **内置「关闭车机热点」工具**（`com.icar03.hotspot`，v1.0）随 APK 分发（assets → 点击安装）。因为各车机 ROM 不同，旁边配有「打开系统热点设置」按钮作兜底 —— 两个入口成对出现。
4. **WiFi 直连需要关闭车机热点。** 这台车上热点与 WiFi Direct 共用射频，热点开着就连不上。首页提示只作建议、不阻塞连接，由你自行决定；「车载热点」模式下热点开启是正常态，提示会相应变化。

### 手机怎么连

首页「手机连接指南」给出两条常见路径：

- **OPPO / 通用无线连接：** 打开手机蓝牙 → 与车机配对 → 关闭车机热点 → 即可使用无线连接。
- **小米 CarWith：** 到手机「设置 → 连接与提示」打开 → 与车机蓝牙配对 → 关闭车机热点 → 即可使用。

理论上所有安卓手机都可以连接本车机。首次正常配对时车机侧**无需按任何按钮**：手机发现车机、车机出现 6 位配对码、在手机上确认即可。

## 功能一览

- 无线接收 ICCOA CarLink 手机（小米 / OPPO / vivo 等）；手机可以放兜里或无线充电板上。
- 有线（USB AOA）模式作为无线的严格替代 —— 切 Tab 即断开当前通道，两者互不抢连接。
- 配对码自动出现，带 30 秒重播看门狗；首页刷新按钮可即时重试。
- 首页直接选投屏分辨率（2K / 1080p）与帧率（30 / 60fps）。
- 应用内**更新检测**：读取 Gitee 发布页，提示下载安装，带 SHA-256 校验与签名校验；首页与设置里都有入口。
- 内置热点关闭工具 + 系统热点设置兜底入口。
- 首页显示车机 IP:5555，便于 adb 连接。
- 完整设置体系（连接、显示、视频、输入、音频、备份、重置）—— 已移除用不上的「诊断」入口。
- 仪表盘镜像与挡风玻璃 HUD 导航（实验性、默认关闭，尚未与本 fork 协议栈一起验证）。
- 中英双语界面；独立包名与签名密钥，可与其他接收端应用并存。

## 安装 / 升级

1. 从 [Releases](https://gitee.com/guo-zhc/MiAuto/releases) 下载 `com.miauto.app_0.2.9.5.apk`。
2. **请先卸载旧版 MiAuto。** 发布版用项目密钥签名；自行构建或用其他密钥签名的包无法覆盖安装，系统会报「应用未安装」。卸载也能避免旧 fork 残留的设置。手机配对会在首次启动时自动重建（车机会重新广播）。
3. 在车机上允许安装未知来源 APK，然后安装。
4. 打开 MiAuto 并在**停车状态**下完成设置；iCAR 03 请选择 **WiFi 直连**。

应用也可自更新：点首页「软件更新检测升级」（或设置里的检查更新），从 Gitee 下载、校验 SHA-256 与签名，再优先用 root / Shizuku 静默安装，否则走系统安装界面（可能需要一次性授予「安装未知应用」权限）。

正常连接使用的最低版本：**Android 9（API 28）**。`minSdk 16` 仅为安装下限；ICCOA BLE 发现需 Android 8.0+ 且只在 9+ 实测通过。面向 Android 16（`compileSdk` / `targetSdk` 36）构建。

已在 iCAR 03 车机、HUAWEI ABR-AL60（Android 12 / arm64）、小米平板 23043RP34C（Android 14 / arm64）、Newland NLS-MT9055-GL（Android 11 / arm64）验证。仪表 / HUD 链路与量产比亚迪车机未在本 fork 上验证。详见[安装文档](docs/INSTALL.md)。**请在停车状态下设置。**

## 构建

需要 **JDK 21**（由 `gradle/gradle-daemon-jvm.properties` 固定）、Android SDK 36、NDK `29.0.14206865`、CMake `3.22.1`。设置 `ANDROID_HOME` 或提供一份不入库的 `local.properties`（`sdk.dir=...`）。

```sh
./gradlew :app:testGithubDebugUnitTest :app:assembleGithubDebug :app:assembleGithubRelease
```

产物位于 `app/build/outputs/apk/github/`。

**ICCOA 协议 SDK 的 dex 不在 git 中**（见 [app/libs/README.md](app/libs/README.md)），入库的只有 `app/stubs/` 下的签名存根 jar。缺少 dex 时构建仍成功，但 APK 不具备 CarWith 能力；存在时 `injectIccoaDex` 追加为新的 `classesN.dex`，再 zipalign 并重签。

Release 签名依赖不入库的 `key.properties`（`storeFile` / `storePassword` / `keyAlias` / `keyPassword`）。切勿提交密钥。自构建 APK 若签名与公开发布版不同，无法覆盖安装。

| 构建类型 | applicationId | 应用名 |
| --- | --- | --- |
| Release | `com.miauto.app` | MiAuto |
| Debug | `com.miauto.app.debug` | MiAuto |

## 下载站

`site/` 下的静态页由 `scripts/build_site.py` 生成 —— 编辑 `site/content.json` 与脚本顶部的 `BASE` / `REPO` / `VERSION` 常量后运行 `python3 scripts/build_site.py`。不要手工改 `site/*/index.html`。

## 致谢与许可

以 [DiAuto Pro](https://github.com/zutaozhong-hash/DiAuto-Pro) → [DiAuto](https://github.com/shihabal3amri/DiAuto) → [Open Headunit](https://github.com/andreknieriem/open-headunit) 为基座，基于其贡献者与 [Michael Reid](https://github.com/mikereidis/headunit) 的工作。采用 **AGPL-3.0** 许可，见 [LICENSE](LICENSE)。

本项目是独立社区项目，与小米、OPPO、vivo、ICCOA、Google、比亚迪、奇瑞均**无隶属、授权或合作关系**。文中提及的产品与公司名称归各自所有者所有。
