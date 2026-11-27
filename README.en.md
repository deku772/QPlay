# MiAuto

MiAuto is an Android-based vehicle connectivity application providing remote vehicle control, status monitoring, and smart connectivity features. The project includes SDK code decompiled from `icar-sdk.dex` and related log analysis resources.

## Project Overview

This project is a reverse engineering research project of an Android vehicle connectivity application, mainly including:

- **EasyLog Logging Framework**: Lightweight Android logging tool supporting multiple log levels and lazy-loaded printing
- **Guava Library**: Google Core Libraries for Java, containing common utility classes
- **Cold Start Performance Test Data**: results of the 0.1.4–0.1.7 cold start and build measurements (summarised under "Performance Test Data"); the raw logcats, build logs and screenshots were removed from the repository in 0.1.10.1 and can be recovered from commit `83fbb79`
- **Head Unit Application Project**: ICCOA CarLink head-unit implementation under `source/` (projection, reverse control, BLE fallback advertising); the latest **published** APK is a Gitee Release attachment (`MiAuto-0.2.9.1.apk`, with full-screen / floating variants; binaries are no longer stored in the repository), checksums in `releases/MiAuto-0.2.9.1*.sha256` and release notes in `docs/releases/v0.2.9.1.md`; the source is at `0.2.9.1` / `versionCode 46`, matching this release
- **Known issue**: ICCOA **wireless** projection has interaction latency when scrolling lists or maps — see "Known issue: wireless projection latency" below. USB wired projection is smooth.

## Repository Layout

| Path | Contents |
|------|----------|
| `source/` | Head-unit Android project (Gradle, multiple flavors; currently `versionName 0.2.8`) |
| `decompiled-sdk/` | SDK sources decompiled from `icar-sdk.dex`; the reference whenever SDK behaviour is in question |
| `docs/` | Adaptation notes, the keyframe-cache evaluation, the Bluetooth discovery comparison, and per-version release notes (`docs/releases/`, up to v0.2.8) |
| `marketing/` | Post copy and artwork for WeChat, Xiaohongshu and Douyin (`marketing/images/`) |
| `releases/` | Only the `.sha256` of each APK; the binaries themselves are Gitee Release attachments |
| `references/` | `.sha256` provenance record of the upstream v0.1.1 baseline (the APK itself has been removed) |
| `tools/` | Release and self-check scripts (`create_release.py`, `check_release_keep.py`, `car_log_capture.sh`) |
| `release-test.png` | Real-device photo (head unit with phone projection on screen), the only image kept at the root |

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

## Known issue: wireless projection latency

**Symptom**: over an ICCOA **wireless** connection, scrolling an app list or map feels laggy and unresponsive, and opening an app hesitates for a moment first; on the **same** head unit and the **same** app, USB wired projection is smooth.

**Finding (measured 2026-11-17)**: this is latency inherent to the protocol-stack choice, not a problem of bit rate, frame rate, resolution, radio band or CPU — and it cannot be fixed from the head-unit side (this project).

Directions verified to make **no difference** and therefore ruled out:

- frame rate 60 → 30: no change
- switching 2.4 GHz / 5 GHz channel: no change
- projection resolution 720p / 1080p / 2K: no change
- flashing the stock ICCOA CarLink (not this modified build): same lag
- asynchronous UIBC touch relay (MOVE throttling + background thread): no change
- video decode-queue backlog: dex instrumentation measured a queue-depth peak of just 19 (capacity 512, 3.7% used), dropping to zero at rest — the queue is healthy, ruled out

**Root cause**: ICCOA wireless projection uses the WFD / Miracast stack (RTSP + RTP); the head-unit closed library `libovmsink.so` and the phone-side OPPO Car+ `libheycastcore.so` contain symbols such as `WfdSource`, `RTPSender` and `wfd_video_latency`. RTP must accumulate frames in a jitter buffer to absorb network jitter, introducing ~100–300 ms of inherent interaction latency. USB (AOA) bypasses this stack and decodes on arrival, hence the smoothness. The only related SDK Java-level switch, `setSupportLowLatencyDecodingMode(true)`, is already enabled by this project; jitter-buffer depth, RTP buffering and retransmission policy all live inside the closed-source `.so` and are unreachable from Java / dex.

**Why no other approach applies**:

- Low-latency schemes such as UltraCast / scrcpy (UDP + FEC + decode-on-arrival) do reduce latency, but require **both** ends to switch protocols. The phone-side OPPO Car+ / CarWith is a system app that only speaks ICCOA, so switching strands the connection — a genuine catch-22.
- Switching codecs (AV1 / VP9) is not viable either: the head unit's MediaCodec has no hardware support, the ICCOA / WFD stack does not negotiate them, and software encode/decode adds more latency. Only H.264 / H.265 are usable in practice (HEVC is H.265).

**This build's mitigation**: the projection resolution default changed from 2K to **1080p** (native panel resolution; the 2K option is kept) — over wireless the 2K canvas is only a negotiation ceiling, the phone still downscales adaptively, adding an extra encode + scale pass for no benefit. For full-frame smoothness use the **USB wired** channel.

Related forensics and diagnostic script: `tools/car_log_capture.sh`, `docs/`.

## Performance Test Data

The cold start and build measurements from 0.1.4 through 0.1.7 are summarised below. The raw logcats, build logs
and screenshots were removed from version control in 0.1.10.1: a single logcat is about 2 MB while carrying only
40-odd MiAuto lines, and the same batch also held several byte-identical UI dumps of the installer screen.
Recover any of them from the initial snapshot commit, e.g.
`git show 83fbb79:cold-start-0.1.7.log > cold-start-0.1.7.log`.

### Cold Start Measurements

All runs were taken on the same head unit, HUAWEI ABR-AL60 (Android 12 / API 31, arm64-v8a).

| Version | MiAuto log lines | Notes |
|------|------------------|------|
| 0.1.4 | 47 | link over `transport=p2p` (`supportP2P=true`, `supportSoftAP=false`) |
| 0.1.5 | 43 | re-recorded on the same unit as a cross-check |
| 0.1.6 | 48 | consistent with 0.1.5 |
| 0.1.6 Beta | 48 | one re-record away from 0.1.6 |
| 0.1.7 | 48 | cold start findings folded into the 0.1.8+ implementation |

### Build Measurements (Gradle 8.13 + JDK 21)

| Version | Target | Duration |
|------|------|------|
| 0.1.5 | release | 2m 56s |
| 0.1.5 | debug | 4m 47s |
| 0.1.6 | release | 20m 40s |
| 0.1.7 | release | 23m 13s |

> The early "performance screenshots" (`cold-0.1.4.png`, `cold-0.1.5.png`, `cold-0.1.7.png`) showed the pairing-code
> screen at cold start rather than any performance curve, and that screen can be re-captured at any time on the
> current build, so they were not kept. The repository root keeps a single real-device photo, `release-test.png`.

## Tech Stack

- **Platform**: Android
- **Minimum supported version**: `minSdk 16` (Android 4.1 / Jelly Bean) for the `github` flavor published from this repository; `minSdk 21` (Android 5.0 / Lollipop) for the `playstore` flavor; built against Android 16 (`compileSdk` / `targetSdk` 36)
- **ICCOA normal connection and use**: requires Android 9 (API 28) or newer — `minSdk 16` is an install floor only, the BLE discovery path needs Android 8.0 / API 26 or newer, and Android 9 is the verified floor (see "Minimum Android version" in `source/README.md`)
- **Language**: mostly Kotlin (269 `.kt` files under `source/app/src/main/java`), plus 31 `.java` files (17 pure policy classes under `com.miauto.app`, 14 inherited base utility classes)
- **Main Dependencies**:
  - Google Guava (Core Utility Library)
  - AndroidX (Android Extension Library)
  - AppCompat (Android Compatibility Library)
- **Connectivity Protocol**: ICCOA CarLink (Xiaomi CarWith / OPPO Car+ / vivo Jovi InCar)
- **Build Environment**: Gradle 8.13 + JDK 21 (Kotlin 1.9.22 does not support newer releases), project directory
  `source/`; artifacts in `source/app/build/outputs/apk/github/{release,debug}/`
- **Build Commands**: `cd source && ./gradlew assembleGithubDebug assembleGithubRelease`; `JAVA_HOME` must point at
  JDK 21 and `ANDROID_HOME` at the Android SDK (the injection step needs its `zipalign` / `apksigner`)
- **SDK dex Injection**: the `injectIccoaDex` finalizer appends `source/app/libs/icar-sdk.dex` to the APK as
  `classesN.dex` and re-signs it; the signing material is a keystore outside the repository, referenced by
  `source/key.properties` (never committed; without it the injection and re-signing have to be redone by hand)

## Version History

| Version | Description |
|------|------|
| 0.1.4 | Initial Version |
| 0.1.5 | Optimized Version |
| 0.1.6 | Beta Test Version |
| 0.1.7 | Official Release Version |
| 0.1.8 | Black-screen fix on screen switch and "last frame" placeholder, steering-wheel key passback, audio focus guard (`versionCode 16`) |
| 0.1.8.1 | The placeholder is now dismissed by a picture probe (a phone that sends no frames keeps the last frame; no maximum hold time), and withdrawn at once on an abnormal disconnect; the last frame is cached at the projected picture's native resolution; resolution and screen density are read at run time; frozen picture after rapid screen switching fixed (background re-bind caused `hasError`) (`versionCode 17`) |
| 0.1.9 | An abnormal drop now waits for the `DISCONNECTED` that carries the reason before re-advertising (3 s safety net), and wireless bring-up failures back off exponentially; audio focus is tracked per source and guidance/notification buffering is raised to 250 ms, fixing "connected, phone playing, car silent" and choppy announcements; the projection screen being raised behind the driver's back and the mirror jumping away on its own are both reined in |
| 0.1.10 | The three day/night decision chains are now one pure policy, fixing "sunrise/sunset selected but never switches"; the head unit reports its day/night state to the phone; added a light skin (`da_*` theme tokens now come in pairs) |
| 0.1.10.1 | BYD channel diagnostics: the fork's package name added to the HUD allow-list, B/C gates no longer misfire (`versionCode 20`) |
| 0.1.11 | In-app online update: a "Check for updates" entry in Settings that reads the Gitee releases page, verifies the download and installs it, with a three-level silent-install fallback (root / Shizuku / system installer) (`versionCode 22`) |
| 0.1.11.1 | CarWith projection "5 GHz only" switch: requests a 5 GHz operating channel before the group forms and checks the `p2p0` frequency afterwards, stopping with a hint when it lands on 2.4 GHz (`versionCode 23`) |
| 0.1.13 | Follow-up stability and compatibility maintenance |
| 0.1.14 | Follow-up stability and compatibility maintenance |
| 0.1.15 | Hotspot-gate and link-establishment robustness fixes (versionCode up to 35) |
| 0.2.0 | Fixed the "open app before hotspot → never connects" self-lock; added a 5-second fallback-rescue policy (`FallbackRescuePolicy`), no more invalid gate-blocked fallback broadcasts (`versionCode 36`) |
| 0.2.1 | Repository migrated to the `deku772` base; update-check assertions aligned |
| 0.2.2 | Dual-APK release pipeline completed |
| 0.2.7 | Added USB wired projection fallback (plug to connect, unplug to standby); fixed the post-unplug projection-screen deadlock and the disappearing status bar during projection; one-tap hotspot SSID / password read; full-screen / floating dual APKs (`versionCode 43`) |
| 0.2.8 | Resolution tiers 2K / 1080p (**default changed to 1080p**, native panel reporting); wireless / USB channels strictly exclusive (tab switch disconnects and reconnects); bundled "disable head-unit hotspot" tool APK; silent-period audio-focus guard; large home / settings buttons and hot-spot warning on the splash screen; CAN sniffing registry and full transaction-code logging (`versionCode 44`) |
| 0.2.9 | Wired tab is silent end-to-end: every advertising exit (init / re-advertise / 30 s watchdog / 5 s fallback broadcast) shares the `usbLinkPreferred` gate, so a restart no longer falls back to wireless (fixes Xiaomi CarWith staying on wireless with the cable plugged in); new "waiting for USB cable" state; default resolution back to 2K; 30/60 fps cast shortcut on the home card (`versionCode 45`) |
| 0.2.9.1 | Regression fix: the projection page hung on "Connecting to your phone…" after unplugging the USB cable (the 0.2.9 "waiting for USB cable" state was missing from the page's exit condition; unplug now returns to standby and the next plug-in reopens the projection) (`versionCode 46`, current version) |

## Usage Instructions

This project is primarily intended for learning and research purposes. Since it contains decompiled code, please comply with relevant laws and regulations and open source licenses, using this project solely for learning and communication.

## License

Please refer to the LICENSE file in the project for specific license information.

## Important Notes

⚠️ This project contains code decompiled from proprietary software, provided for learning and research purposes only. Please do not use it for commercial purposes. Ensure compliance with relevant laws and regulations before use.