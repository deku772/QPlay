# MiAuto

MiAuto is an Android-based vehicle connectivity application providing remote vehicle control, status monitoring, and smart connectivity features. The project includes SDK code decompiled from `icar-sdk.dex` and related log analysis resources.

## Project Overview

This project is a reverse engineering research project of an Android vehicle connectivity application, mainly including:

- **EasyLog Logging Framework**: Lightweight Android logging tool supporting multiple log levels and lazy-loaded printing
- **Guava Library**: Google Core Libraries for Java, containing common utility classes
- **Cold Start Performance Test Data**: Cold start performance test logs and screenshots across different versions
- **Head Unit Application Project**: ICCOA CarLink head-unit implementation under `source/` (projection, reverse control, BLE fallback advertising); the installable APK is published as a Gitee Release attachment (`MiAuto-0.1.8.1.apk`; binaries are no longer stored in the repository); its checksum is in `releases/MiAuto-0.1.8.1.apk.sha256`, release notes in `docs/releases/v0.1.8.1.md`

## Main Components

### EasyLog Logging Framework

Located at `decompiled-sdk/sources/com/easy/logger/EasyLog.java`, provides the following features:

- **Log Levels**: VERBOSE, DEBUG, INFO, WARN, ERROR, ASSERT, ALL
- **Log Output**: Supports log printing with exception stack traces
- **Lazy-Loaded Printing**: Supports delay printing via the `LazyPrintFunction` interface
- **Log Prefix**: Customizable log prefix
- **Level Control**: Dynamically set log output level

```java
// Set log level
EasyLog.setLevel(EasyLog.DEBUG);

// Print log
EasyLog.d("Tag", "Debug message");
EasyLog.e("Tag", "Error message", exception);
```

### Android Resource Files

The R.java file contains standard resource references for Android applications, including:
- Animations (anim)
- Attributes (attr)
- Colors (color)
- Dimensions (dimen)
- Drawable resources
- Layouts (layout)
- Strings (string)
- Styles (style)

### Guava Utility Library

The project integrates core functionalities of the Google Guava library:

- **Basic Utilities** (com.google.common.base)
  - Optional: Optional value handling
  - Preconditions: Parameter validation
  - Strings: String utilities
  - CharMatcher: Character matching
  - CaseFormat: Naming format conversion
  - Splitter/Joiner: String splitting and joining

- **Caching** (com.google.common.cache)
  - CacheBuilder: High-performance cache builder
  - LoadingCache: Cache supporting automatic loading
  - CacheStats: Cache statistics

### Projection Frame Cache (added in 0.1.8)

Located in `source/app/src/main/java/com/miauto/app/`, removes the black gap when leaving the projection
screen and coming back:

- **LastFrameGrabber**: captures the current frame with `PixelCopy` when leaving the projection screen
  (Android 8.0 / API 26 and above; older versions simply skip the placeholder)
- **LastFrameCache**: holds that frame and shows it as a placeholder on return; released immediately when
  the session ends, the projecting phone changes, or the resolution/orientation changes
- **SurfaceBindPolicy**: decides whether a `surfaceChanged` size is a rotation transition, so only the
  final size is bound and the decoder output surface is not swapped twice
- **Picture probe (added in 0.1.8.1)**: the placeholder is dismissed by `LastFrameGrabber.sample()`,
  which samples a thumbnail on a timer — it fades out only once the projected picture really shows
  content. A phone that sends no frames keeps the last frame on screen; there is no "dismiss on
  timeout" any more
- **DeviceDisplay (added in 0.1.8.1)**: the single source of resolution and screen density, read from the
  system at run time (API 30+ uses `WindowManager#getCurrentWindowMetrics`, otherwise
  `Display#getRealMetrics`). When the values cannot be read it reports "not ready" and the caller
  retries; nothing falls back to a hardcoded width, height or DPI, and nothing is cached

## Performance Test Data

The project contains relevant files for cold start performance testing:

### Log Files
- `cold-start-0.1.4.log` - 0.1.4 version cold start log
- `cold-start-0.1.5.log` - 0.1.5 version cold start log
- `cold-start-0.1.6.log` - 0.1.6 version cold start log
- `cold-start-0.1.6b.log` - 0.1.6 Beta version cold start log
- `cold-start-0.1.7.log` - 0.1.7 version cold start log

### Performance Screenshots
- `cold-0.1.4.png` - 0.1.4 version performance screenshot
- `cold-0.1.5.png` - 0.1.5 version performance screenshot
- `cold-0.1.7.png` - 0.1.7 version performance screenshot

### Build Logs
- `build-0.1.5.log`
- `build-0.1.6.log`
- `build-0.1.7.log`

## Tech Stack

- **Platform**: Android
- **Language**: Java
- **Main Dependencies**:
  - Google Guava (Core Utility Library)
  - AndroidX (Android Extension Library)
  - AppCompat (Android Compatibility Library)
- **Connectivity Protocol**: ICCOA CarLink (Xiaomi CarWith / OPPO Car+ / vivo Jovi InCar)
- **Build Environment**: Gradle 8.13 + JDK 21, project directory `source/`; artifacts in
  `source/app/build/outputs/apk/github/{release,debug}/`

## Version History

| Version | Description |
|------|------|
| 0.1.4 | Initial Version |
| 0.1.5 | Optimized Version |
| 0.1.6 | Beta Test Version |
| 0.1.7 | Official Release Version |
| 0.1.8 | Black-screen fix on screen switch and "last frame" placeholder, steering-wheel key passback, audio focus guard (`versionCode 16`) |
| 0.1.8.1 | The placeholder is now dismissed by a picture probe (a phone that sends no frames keeps the last frame; no maximum hold time), and withdrawn at once on an abnormal disconnect; the last frame is cached at the projected picture's native resolution; resolution and screen density are read at run time; frozen picture after rapid screen switching fixed (background re-bind caused `hasError`) (`versionCode 17`, current version) |

## Usage Instructions

This project is primarily intended for learning and research purposes. Since it contains decompiled code, please comply with relevant laws and regulations and open source licenses, using this project solely for learning and communication.

## License

Please refer to the LICENSE file in the project for specific license information.

## Important Notes

⚠️ This project contains code decompiled from proprietary software, provided for learning and research purposes only. Please do not use it for commercial purposes. Ensure compliance with relevant laws and regulations before use.