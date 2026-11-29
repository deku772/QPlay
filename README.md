# MiAuto

[English](README.en.md)

MiAuto 是运行在**车机端**的 ICCOA CarLink 接收端：把小米 CarWith、OPPO Car+、vivo Jovi InCar 等支持 ICCOA 的手机投屏到车机。手机端无需安装应用，车机也无需 root、刷机或额外硬件。

本仓库是 **iCAR 03** 车机适配版。

当前版本：**0.3.3**（versionCode 57）

## 下载与安装

- 下载地址：[Gitee Releases](https://gitee.com/deku772/MiAuto/releases)
- 如果系统提示「签名不一致 / 无法安装」，先卸载旧版再安装（安装包签名在早期版本变更过）。
- 应用内「检查更新」只负责下载并校验安装包，随后拉起**系统安装界面**，由你手动点击安装，不会静默安装。

## 连接方式

### Wi-Fi 直连（推荐）

- 兼容性最好：小米 CarWith、OPPO Car+、vivo Jovi InCar 都支持；**OPPO 只能使用这种方式**。
- 连接前请**关闭车机热点**：热点与 Wi-Fi Direct 共用射频，热点开着时直连可能失败。
- 无线直连在滑动列表、地图时可能有约 100–300 ms 的固有延迟，这是 ICCOA 无线协议栈决定的。

### 车载热点（备选）

- 需要手机支持“自动加入车机热点”：CarWith 会在配对后通过蓝牙自动加入，手机不需要手动连 Wi-Fi。
- 用内置的「热点控制工具」（v1.4）一键开启并**固定**热点，车机重启后会自动把名称密码写回；车机 Wi-Fi 与热点可以同时工作，开热点不会断网。
- 车机没有网络也没关系，手机会自动使用移动数据。
- 注意：OPPO 等部分手机的 Car+ 在连接时会关闭 Wi-Fi，只能使用「Wi-Fi 直连」，请不要选这一项。
- MiAuto 不会替你开关热点，热点始终由你控制。

### USB 有线

- 插线即连、拔线回待机，最流畅、最稳定。
- 适合长时间投屏或对操作跟手要求高的场景。

## 主要功能

- 无线 / USB 有线 ICCOA CarLink 接收（CarWith、Car+、Jovi InCar 等）。
- 自动配对码、30 秒重播看门狗、首页手动刷新。
- 投屏分辨率 2K / 1080p、帧率 30 / 60 快捷切换。
- 首页显示车机 IP:5555，可直接 `adb connect`。
- 内置「热点控制工具」（v1.4），可打开系统热点设置并固定热点；侧栏另有「语音唤醒」（停用腾讯语音引擎，重启后省约 385 MB）与「Root 权限」（开/关厂商 root 通道，局域网 23 端口始终封禁）两页。
- 应用内检查更新：同一版本下载一次后复用安装包，不重复下载；调用系统安装器。
- 完整设置项：连接、显示、视频、输入、音频、备份与重置；中英双语界面。

## 构建

需要 JDK 21 与 Android SDK：

```bash
cd source
./gradlew assembleGithubDebug      # 调试包
./gradlew assembleGithubRelease    # 签名发布包
```

产物位于 `source/app/build/outputs/apk/github/{debug,release}/`。

## 目录

| 路径 | 内容 |
|------|------|
| `source/` | 车机端 Android 工程 |
| `decompiled-sdk/` | 车机 `icar-sdk.dex` 的反编译参考 |
| `docs/` | 适配说明与方案评估 |
| `releases/` | 各版本 APK 的 SHA-256 校验值（APK 走 Releases 附件） |
| `tools/` | 发布与自检脚本 |

本仓库包含基于 GPL 授权的上游代码，许可证全文见 [LICENSE](LICENSE)。
