# MiAuto

MiAuto 是一款基于 Android 平台的汽车互联应用，提供车辆远程控制、状态监控和智能互联功能。该项目包含从 `icar-sdk.dex` 反编译的 SDK 代码以及相关的日志分析资源。

## 项目概述

本项目是一个 Android 汽车互联应用的逆向工程研究项目，主要包含：

- **EasyLog 日志框架**：轻量级 Android 日志工具，支持多种日志级别和懒加载打印
- **Guava 库**：Google Core Libraries for Java，包含常用的工具类
- **冷启动性能测试数据**：0.1.4–0.1.7 的冷启动与构建实测结论（汇总在「性能测试数据」一节）；原始 logcat、构建日志与截图已于 0.1.10.1 清理出库，原件可按提交 `83fbb79` 取回
- **车机端应用工程**：`source/` 下的 ICCOA CarLink 车机端实现（投屏、反向控制、BLE 兜底广播）；
  最新一版**已发布**安装包是 `MiAuto-0.2.8.apk`（含全屏 / 浮窗双包，本仓库 Gitee Releases 附件，仓库内不再随库存放二进制），
  SHA-256 校验值见 `releases/MiAuto-0.2.8*.sha256`，发布说明见 `docs/releases/v0.2.8.md`；
  仓库代码即此版本（`0.2.8` / `versionCode 44`）
- **当前已知问题**：ICCOA **无线**投屏在滑动列表 / 地图时有交互延迟，详见下方「当前已知问题」一节；有线（USB）投屏流畅

## 仓库结构

| 路径 | 内容 |
|------|------|
| `source/` | 车机端 Android 工程（Gradle 多 flavor，当前 `versionName 0.2.8`） |
| `decompiled-sdk/` | 从 `icar-sdk.dex` 反编译的 SDK 源码，核对 SDK 行为时以它为准 |
| `docs/` | 适配说明、关键帧缓存方案评估、蓝牙发现协议对照，以及各版本发布说明（`docs/releases/`，收录到 v0.2.8） |
| `marketing/` | 公众号 / 小红书 / 抖音发布文案与配图（`marketing/images/`） |
| `releases/` | 只放各版本 APK 的 `.sha256` 校验值，APK 本体走 Gitee Releases 附件 |
| `references/` | 上游 v0.1.1 基线的 `.sha256` 溯源记录（APK 本体已出库） |
| `tools/` | 发布与自检脚本（`create_release.py`、`check_release_keep.py`、`car_log_capture.sh`） |
| `release-test.png` | 真机实拍（车机 + 手机投屏同屏），根目录唯一保留的图片 |

## 主要组件

### EasyLog 日志框架

位于 `decompiled-sdk/sources/com/easy/logger/EasyLog.java`，提供以下功能：

- **日志级别**：VERBOSE、DEBUG、INFO、WARN、ERROR、ASSERT、ALL
- **日志输出**：支持带异常堆栈的日志打印
- **懒加载打印**：支持 `LazyPrintFunction` 接口实现延迟打印
- **日志前缀**：可自定义日志前缀
- **级别控制**：可动态设置日志输出级别

```java
// 设置日志级别
EasyLog.setLevel(EasyLog.DEBUG);

// 打印日志
EasyLog.d("Tag", "Debug message");
EasyLog.e("Tag", "Error message", exception);
```

### Android 资源文件

R.java 文件包含了 Android 应用的标准资源引用，包括：

- 动画 (anim)
- 属性 (attr)
- 颜色 (color)
- 尺寸 (dimen)
- Drawable 资源
- 布局 (layout)
- 字符串 (string)
- 样式 (style)

### Guava 工具库

项目集成了 Google Guava 库的核心功能：

- **基础工具** (com.google.common.base)
  - Optional：可选值处理
  - Preconditions：参数校验
  - Strings：字符串工具
  - CharMatcher：字符匹配
  - CaseFormat：命名格式转换
  - Splitter/Joiner：字符串分割与连接

- **缓存** (com.google.common.cache)
  - CacheBuilder：高性能缓存构建器
  - LoadingCache：支持自动加载的缓存
  - CacheStats：缓存统计

### 投屏画面缓存（0.1.8 新增）

位于 `source/app/src/main/java/com/miauto/app/`，用于消除「切出投屏页再回来」期间的黑屏：

- **LastFrameGrabber**：切出投屏页时用 `PixelCopy` 拷下当前画面（Android 8.0 / API 26 起；更低版本自动不占位）
- **LastFrameCache**：缓存该帧，回来时先作占位图显示；会话结束、切换投屏设备、分辨率或横竖屏变化时立即释放
- **SurfaceBindPolicy**：判定某次 `surfaceChanged` 的尺寸是否为旋转过渡态，只绑定终态那一次，避免重复换输出面
- **出画探测（0.1.8.1 新增）**：占位图的撤销由 `LastFrameGrabber.sample()` 周期性拷一张缩略图判定 —— 只有投屏画面上真的出画了才淡出。手机不出帧就一直保留最后一帧，不再有到点必定黑屏的定时器
- **DeviceDisplay（0.1.8.1 新增）**：分辨率与屏幕密度的唯一数据源，运行时向系统读取（API 30+ 用 `WindowManager#getCurrentWindowMetrics`，否则用 `Display#getRealMetrics`）。取不到时返回「未就绪」由调用方延迟重试，不退回任何写死的宽高或 DPI；取值不缓存，每次调用都现问系统（旋转、窗口缩放、切换外接屏后拿到的就是新值）

## 当前已知问题：无线投屏的交互延迟

**现象**：ICCOA **无线**连接下，滑动应用列表或地图时有明显卡顿感、「不跟手」，点开应用先顿一下；同样的车机、同样的 App，**USB 有线投屏流畅**。

**排查结论（2026-11-17 实测）**：这是协议栈选型的固有延迟，不是码率 / 帧率 / 分辨率 / 频段 / CPU 的问题，车机端（本项目）改不动。

已经逐项验证**无效**、可以排除的方向：

- 帧率 60 → 30：无区别
- 2.4 GHz / 5 GHz 换信道：无区别
- 投屏分辨率 720p / 1080p / 2K：无区别
- 刷原版 ICCOA CarLink（非本改造版）：一样卡
- UIBC 触摸回传异步化（MOVE 节流 + 后台线程）：无区别
- 视频解码队列积压：dex 打点实测队列深度峰值仅 19（容量 512，占用 3.7%），静止即归零，队列健康，排除

**根因**：ICCOA 无线投屏走的是 WFD / Miracast 协议栈（RTSP + RTP，车机侧闭环库 `libovmsink.so`、手机侧 OPPO Car+ 的 `libheycastcore.so` 中可见 `WfdSource` / `RTPSender` / `wfd_video_latency` 等符号）。RTP 必须攒帧进入 jitter buffer 抗网络抖动，带来约 100–300 ms 的固有交互延迟；USB（AOA）不过这套栈，包到即解，所以流畅。SDK Java 层唯一相关开关 `setSupportLowLatencyDecodingMode(true)` 项目已开启；jitter buffer 深度、RTP 缓冲、重传策略等参数全部埋在闭源 so 里，Java / dex 层无法访问。

**为什么不用其它方案解决**：

- UltraCast / scrcpy 一类低延迟方案（UDP + FEC + 包到即解）确实能把延迟压下，但**必须手机端和车机端同时换成该协议**。手机端 OPPO Car+ / CarWith 是系统应用、只认 ICCOA，换协议就连不上，属于两难。
- 换编码（AV1 / VP9）也不成立：车机 MediaCodec 无硬件支持，ICCOA / WFD 栈不协商，软编软解延迟更高。实际可用的只有 H.264 / H.265（HEVC 即 H.265）。

**本版的应对**：投屏分辨率默认从 2K 改为 **1080p**（面板原生分辨率，2K 选项保留）——无线下 2K 画布只是协商上限，手机端仍会自适应降档，白白多一层编码 + 缩放；需要满帧流畅请用 **USB 有线**通道。

相关取证与诊断脚本见 `tools/car_log_capture.sh`、`docs/`。

## 性能测试数据

0.1.4–0.1.7 的冷启动与构建实测结论汇总如下。原始 logcat、构建日志与截图已于 0.1.10.1 从版本控制移除：
单份 logcat 约 2 MB，其中 MiAuto 关键行只有 40 余条，长期随仓库分发没有收益；同一批文件里还有多份内容完全相同的
安装界面 dump。需要原件时按初始快照提交取回，例如
`git show 83fbb79:cold-start-0.1.7.log > cold-start-0.1.7.log`。

### 冷启动实测

实测机型统一为 HUAWEI ABR-AL60（Android 12 / API 31，arm64-v8a）。

| 版本 | MiAuto 关键日志行 | 记录 |
|------|------------------|------|
| 0.1.4 | 47 | 建链方式 `transport=p2p`（`supportP2P=true`、`supportSoftAP=false`） |
| 0.1.5 | 43 | 同机型重录复核 |
| 0.1.6 | 48 | 与 0.1.5 结论一致 |
| 0.1.6 Beta | 48 | 与 0.1.6 仅一次重录之差 |
| 0.1.7 | 48 | 冷启动结论此后并入 0.1.8+ 实现 |

### 构建实测（Gradle 8.13 + JDK 21）

| 版本 | 目标 | 耗时 |
|------|------|------|
| 0.1.5 | release | 2m 56s |
| 0.1.5 | debug | 4m 47s |
| 0.1.6 | release | 20m 40s |
| 0.1.7 | release | 23m 13s |

> 早期「性能截图」（`cold-0.1.4.png`、`cold-0.1.5.png`、`cold-0.1.7.png`）拍的是冷启动时的配对码界面，
> 并不是性能曲线，同等界面在现行版本可随时重截，故未保留。根目录只保留一张真机实拍 `release-test.png`。

## 技术栈

- **平台**：Android
- **最低支持版本**：`github` flavor（本仓库发布页 APK）`minSdk 16`，即 Android 4.1（Jelly Bean）起；`playstore` flavor `minSdk 21`，即 Android 5.0（Lollipop）起；应用面向 Android 16（`compileSdk` / `targetSdk` 36）
- **ICCOA 正常连接并使用**：需 Android 9（API 28）起 —— minSdk 16 仅为安装下限，BLE 发现路径要求 Android 8.0 / API 26 以上，实测确认至 Android 9（详见 `source/README.zh-CN.md`「最低 Android 版本」）
- **语言**：Kotlin 为主（`source/app/src/main/java` 下 269 个 `.kt`），另有 31 个 `.java`（`com.miauto.app` 下的纯策略类 17 个 + 基座工具类 14 个）
- **主要依赖**：
  - Google Guava (核心工具库)
  - AndroidX (Android 扩展库)
  - AppCompat (Android 兼容库)
- **互联协议**：ICCOA CarLink（小米 CarWith / OPPO Car+ 车联 / vivo Jovi InCar）
- **构建环境**：Gradle 8.13 + JDK 21（Kotlin 1.9.22 不支持更高版本），工程目录 `source/`；产物在 `source/app/build/outputs/apk/github/{release,debug}/`
- **构建命令**：`cd source && ./gradlew assembleGithubDebug assembleGithubRelease`；`JAVA_HOME` 指向 JDK 21，`ANDROID_HOME` 指向 Android SDK（注入步骤要用其中的 `zipalign` / `apksigner`）
- **SDK dex 注入**：`injectIccoaDex`（finalizer 任务）把 `source/app/libs/icar-sdk.dex` 追加为 `classesN.dex` 并重签 APK；签名材料由 `source/key.properties` 指向仓库外的 keystore（不入库，缺失时注入与重签需人工补做）

## 版本历史

| 版本 | 描述 |
|------|------|
| 0.1.4 | 初始版本 |
| 0.1.5 | 优化版本 |
| 0.1.6 | Beta 测试版本 |
| 0.1.7 | 正式发布版本 |
| 0.1.8 | 切页黑屏处置与「最后一帧保持」、方向盘按键回传、投屏音频焦点看护（`versionCode 16`） |
| 0.1.8.1 | 占位图改由「出画探测」决定去留（手机不出帧就一直保留最后一帧，取消最长停留时间），异常断连立即撤图；最后一帧按投屏真实分辨率缓存，恢复时不再发虚；分辨率与屏幕密度改为运行时读取，取不到时延迟重试；修复快速切页后画面冻结（后台重绑输出面导致 `hasError`）（`versionCode 17`） |
| 0.1.9 | 异常断连先等带原因的 `DISCONNECTED` 再重播（3 s 兜底），无线建链失败改指数退避；音频焦点按音源分离，导航与通知缓冲抬到 250 ms，修「连着、手机在放歌、车机没声」与播报发碎；投屏页被蓝牙自动前台化、画面自己跳走的问题收敛 |
| 0.1.10 | 昼夜判定三条链合一为纯策略，修「选了日出日落却永不切换」，车机昼夜状态回传手机，新增亮色皮肤（`da_*` 主题令牌成对） |
| 0.1.10.1 | BYD 通道诊断：HUD 白名单补 fork 包名，B/C 门禁不再误判（`versionCode 20`） |
| 0.1.11 | 应用内在线更新：设置页「检查更新」入口，读取 Gitee 发布页比对版本，下载校验后安装，root/Shizuku 静默安装三级回退（`versionCode 22`） |
| 0.1.11.1 | CarWith 投屏「仅 5G」开关：建组前请求 5G 工作信道、组建后校验 `p2p0` 实际频率，落在 2.4G 则停机提示（`versionCode 23`） |
| 0.1.13 | 后续稳定性与兼容性维护 |
| 0.1.14 | 后续稳定性与兼容性维护 |
| 0.1.15 | 热点闸门禁与建链鲁棒性修复（`versionCode` 递增至 35） |
| 0.2.0 | 修复「先开应用后开热点就一直连不上」自锁链路；新增 5 秒兜底自救策略（`FallbackRescuePolicy`），门禁拦下的无效兜底广播不再发出（`versionCode 36`） |
| 0.2.1 | 仓库迁移到 `deku772` 基址，更新检查断言对齐 |
| 0.2.2 | 双包发布链完善 |
| 0.2.7 | 新增 USB 有线投屏备用通道（插线即连、拔线回待机）；修拔线后投屏页假死、投屏时状态栏消失；一键读取热点名称与密码；全屏 / 浮窗双包（`versionCode 43`） |
| 0.2.8 | 分辨率档 2K / 1080p（**默认改 1080p**，面板原生直报）；无线 / USB 通道严格互斥（Tab 切换即断开重连）；内置「关闭车机热点」工具 APK 分发；静默期音频焦点看护；主页 / 设置大按钮、启动页热点警告；CAN 嗅探注册表与全事务码日志（`versionCode 44`） |
| 0.2.9 | 有线档全程静默：所有广播出口（init / 重播 / 30 秒看门狗 / 5 秒兜底广播）共用 `usbLinkPreferred` 门禁，重启后不再回无线（修小米 CarWith 插线仍走无线）；新增「等待插入数据线」状态；默认分辨率恢复 2K；主页投屏帧率 30/60 快捷档（`versionCode 45`） |
| 0.2.9.1 | 回归修复：USB 有线投屏拔线后投屏页假死在「正在连接手机…」（0.2.9 的「等待插入数据线」状态未接进投屏页退出判断；拔线即回待机页，插线自动重开投屏）（`versionCode 46`，当前版本） |

## 使用说明

本项目主要用于学习和研究目的。由于包含反编译代码，请遵守相关法律法规和开源许可证，仅将本项目用于学习交流。

## 许可证

请参考项目中的 LICENSE 文件了解具体的许可证信息。

## 注意事项

⚠️ 本项目包含从闭源软件反编译的代码，仅供学习研究使用，请勿用于商业目的。使用前请确保遵守相关法律法规。