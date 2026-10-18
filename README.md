# MiAuto

MiAuto 是一款基于 Android 平台的汽车互联应用，提供车辆远程控制、状态监控和智能互联功能。该项目包含从 `icar-sdk.dex` 反编译的 SDK 代码以及相关的日志分析资源。

## 项目概述

本项目是一个 Android 汽车互联应用的逆向工程研究项目，主要包含：

- **EasyLog 日志框架**：轻量级 Android 日志工具，支持多种日志级别和懒加载打印
- **Guava 库**：Google Core Libraries for Java，包含常用的工具类
- **冷启动性能测试数据**：不同版本的冷启动性能测试日志和截图
- **车机端应用工程**：`source/` 下的 ICCOA CarLink 车机端实现（投屏、反向控制、BLE 兜底广播）；
  安装包见本仓库 Gitee Releases 附件（`MiAuto-0.1.8.1.apk`，仓库内不再随库存放二进制）；
  SHA-256 校验值见 `releases/MiAuto-0.1.8.1.apk.sha256`，发布说明见 `docs/releases/v0.1.8.1.md`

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

## 性能测试数据

项目中包含了冷启动性能测试的相关文件：

### 日志文件

- `cold-start-0.1.4.log` - 0.1.4 版本冷启动日志
- `cold-start-0.1.5.log` - 0.1.5 版本冷启动日志
- `cold-start-0.1.6.log` - 0.1.6 版本冷启动日志
- `cold-start-0.1.6b.log` - 0.1.6 Beta 版冷启动日志
- `cold-start-0.1.7.log` - 0.1.7 版本冷启动日志

### 性能截图

- `cold-0.1.4.png` - 0.1.4 版本性能截图
- `cold-0.1.5.png` - 0.1.5 版本性能截图
- `cold-0.1.7.png` - 0.1.7 版本性能截图

### 构建日志

- `build-0.1.5.log`
- `build-0.1.6.log`
- `build-0.1.7.log`

## 技术栈

- **平台**：Android
- **语言**：Java
- **主要依赖**：
  - Google Guava (核心工具库)
  - AndroidX (Android 扩展库)
  - AppCompat (Android 兼容库)
- **互联协议**：ICCOA CarLink（小米 CarWith / OPPO Car+ 车联 / vivo Jovi InCar）
- **构建环境**：Gradle 8.13 + JDK 21，工程目录 `source/`；产物在 `source/app/build/outputs/apk/github/{release,debug}/`

## 版本历史

| 版本 | 描述 |
|------|------|
| 0.1.4 | 初始版本 |
| 0.1.5 | 优化版本 |
| 0.1.6 | Beta 测试版本 |
| 0.1.7 | 正式发布版本 |
| 0.1.8 | 切页黑屏处置与「最后一帧保持」、方向盘按键回传、投屏音频焦点看护（`versionCode 16`） |
| 0.1.8.1 | 占位图改由「出画探测」决定去留（手机不出帧就一直保留最后一帧，取消最长停留时间），异常断连立即撤图；最后一帧按投屏真实分辨率缓存，恢复时不再发虚；分辨率与屏幕密度改为运行时读取，取不到时延迟重试；修复快速切页后画面冻结（后台重绑输出面导致 `hasError`）（`versionCode 17`，当前版本） |

## 使用说明

本项目主要用于学习和研究目的。由于包含反编译代码，请遵守相关法律法规和开源许可证，仅将本项目用于学习交流。

## 许可证

请参考项目中的 LICENSE 文件了解具体的许可证信息。

## 注意事项

⚠️ 本项目包含从闭源软件反编译的代码，仅供学习研究使用，请勿用于商业目的。使用前请确保遵守相关法律法规。