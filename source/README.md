# MiAuto

**Xiaomi CarWith, OPPO Car+, vivo Jovi InCar and other ICCOA CarLink phones, on your car's head
unit. Wireless.**

**MiAuto runs on the car**, advertises itself as an ICCOA CarLink-capable head unit, and pairs
with a phone that already supports it — Xiaomi CarWith, OPPO Car+ 车联, vivo Jovi InCar and
others. Your phone keeps its own maps, music and calling apps — nothing extra is installed on
the phone, and the car needs no companion account, dongle, cable, root or firmware modification.

> **This repository is built on [DiAuto Pro](https://github.com/zutaozhong-hash/DiAuto-Pro)**,
> which is an independent fork of [DiAuto](https://github.com/shihabal3amri/DiAuto), which in
> turn is an independent fork of [Open Headunit](https://github.com/andreknieriem/open-headunit).
> The car-side shell, the settings tree and the BYD cluster / HUD outputs come from that
> lineage; the phone-side protocol has been replaced with ICCOA CarLink — the one protocol that
> Xiaomi CarWith, OPPO Car+ and vivo Jovi InCar all speak.
> See [Credits and license](#credits-and-license) below.

[Download & installation](https://gitee.com/guo-zhc/MiAuto/releases) ·
[Issues](https://gitee.com/guo-zhc/MiAuto/issues)

[English](README.md) · [简体中文](README.zh-CN.md)

![The car waiting with a 6-digit pairing code, and the CarWith session name](site/assets/connect.png)

## What's new in 0.1.10.1

Current version (`versionCode 20` / `versionName 0.1.10.1`). The 0.1.1 notes below are kept as
history — everything from 0.1.2 onwards was built on top of them:

- **0.1.2 – 0.1.7 — low-end head units actually get discovered.** A fallback 31-byte BLE advertiser
  for chips that return success from `startAdvertisingSet()` while transmitting nothing; a USB (AOA)
  transport that bypasses BLE discovery entirely; diagnostic report export that works down to
  Android 9.
- **0.1.8 / 0.1.8.1 — the projection screen stops going black.** The last frame is held while the
  surface is re-attached and dropped only when the phone really sends a picture; steering-wheel
  media keys reach the phone again; audio focus is taken per audio source; resolution and density
  are read from the system instead of being hardcoded.
- **0.1.9 — reconnects stop fighting themselves, audio stops dropping.** An abnormal drop waits for
  the `DISCONNECTED` that carries the reason before re-advertising; wireless bring-up failures back
  off exponentially; navigation guidance and notification tones are no longer choppy.
- **0.1.10 / 0.1.10.1 — day/night finally works.** The three decision chains are one policy, so
  "sunrise/sunset" now switches; the head unit reports its day/night state to the phone; a light
  skin was added; the BYD HUD allow-list covers this fork's package name.

Release notes: `source/CHANGELOG.md` (and the Chinese versions beside it).

## What's new in 0.1.1

Wording only — behaviour is identical to 0.1.0.

- ICCOA CarLink is a standard jointly initiated by Xiaomi, OPPO and vivo, so the home screen,
  the About and Support screens and the legal notice now name Xiaomi CarWith, OPPO Car+ and
  vivo Jovi InCar together instead of Xiaomi alone.
- The legal notice now explains what ICCOA CarLink is, and lists OPPO and vivo alongside
  Xiaomi, ICCOA, Google and BYD.
- Added Traditional Chinese home-screen strings; a zh-TW device used to fall back to English.

## What's new in 0.1.0

First public release.

- Wireless ICCOA CarLink reception on the car — Xiaomi CarWith, OPPO Car+ and vivo Jovi InCar
  phones included — with a 6-digit pairing code shown on the car screen and confirmed on the
  phone.
- A **30-second re-advertise watchdog**: while the car is unconnected it restarts its
  advertisement, which brings back a pairing prompt that was dismissed on the phone without
  restarting the app.
- The **full settings tree inherited from the base project** — connection, display, video,
  input, audio, backup, reset and diagnostics.
- The inherited **instrument cluster and HUD projection paths**, kept for cars that expose
  those areas and off by default.
- Its own package name (`com.miauto.app`) and its own release signing key, so MiAuto installs
  next to other receiver apps on the same head unit.

## Headline features

Each item below is described with its actual state, not just its promise.

### 1. Phone connectivity on the car

The app advertises an ICCOA CarLink head unit — the kind Xiaomi CarWith, OPPO Car+ and vivo
Jovi InCar all connect to; the phone finds it in the nearby-device list, a 6-digit code is
confirmed on the phone, and the phone screen appears on the car. There is no button to press
on the car side for a normal first pairing.

The car-side codebase still contains the Android Auto half of the base project. It is kept
only as a foreground keep-alive, and its Android-Auto-only side effects are deliberately
disabled through a build flag, because the ones that matter here would fight the CarWith
session for the Wi-Fi Direct group and the local hotspot it needs for its data channel.

### 2. A pairing prompt that comes back

The failure mode worth engineering against is a pairing prompt the user dismissed on the
phone. The car is still advertising, but the phone will not show the dialog again by itself,
and the previous behaviour was that the app had to be restarted.

MiAuto re-advertises every 30 seconds while it is not connected:

| Mechanism | Behaviour |
| --- | --- |
| Watchdog | `30 s` timer; on expiry, if still unconnected, re-advertise and schedule the next round |
| Re-advertise is stop-then-start | Repeating an unchanged advertisement is ignored, so the advertisement is restarted instead |
| Never interrupts a session | Skipped while a session is coming up or when a cast is running |
| Timer resets on a new code | The user gets the full 30 seconds to confirm |
| Manual entry point | A refresh button on the home screen retries immediately; visible only while unconnected |

### 3. Instrument cluster and HUD paths

The base project targets the instrument cluster area that BYD already exposes to third-party
apps, plus the windshield navigation outputs (arrows, distance, street names). Both paths are
carried over into MiAuto for cars that expose them.

The cluster mirror is **experimental and off by default**. Where the cluster area is not shared
with apps, the setting reports the feature as unavailable rather than failing. Cluster
projection is opt-in per car; the mirror timing control below it is intentionally always shown,
because a control that hides itself is indistinguishable from a feature that was never built.

**These two paths are carried over and are not yet verified with MiAuto's protocol stack.**

## Features

- Wireless reception for ICCOA CarLink phones (Xiaomi CarWith, OPPO Car+, vivo Jovi InCar and
  others); the phone stays in a pocket or on a wireless charger.
- Automatic pairing code, with the 30-second re-advertise watchdog described above.
- Full settings tree: connection, display, video, input, audio, backup, reset and diagnostics.
- Instrument cluster mirror and windshield HUD navigation, for cars that expose those areas.
- Car-friendly home screen: large pairing digits, a refresh button, one entry into settings.
- Own package name and signing key, so it coexists with other receiver apps.
- English and Simplified Chinese download page; the app itself ships the community
  translations inherited from the base project.

## Compatibility and setup

**Verified on a Newland NLS-MT9055-GL running Android 11 (arm64):** the app installs, starts,
advertises, shows a pairing code, completes a CarWith session, and the pairing code survives a
cold start.

**Verified on this fork’s own head units:** HUAWEI ABR-AL60 (Android 12 / API 31, arm64) — the
device behind the low-end adaptation work (fallback BLE advertising, USB pairing, diagnostic
export down to Android 9) and the cold-start measurements; Xiaomi Pad 23043RP34C (Android 14 /
API 34, arm64) — the device behind the projection, audio-focus and day/night work from 0.1.9 to
0.1.10.1.

**Not yet verified:** installation and pairing on a BYD or other production head unit, and the
instrument cluster / HUD projection paths. If you run one of those setups, expect to be an
early tester, and please report what you see.

### Minimum Android version

| Flavor | minSdk | Minimum Android | Distributed as |
| --- | --- | --- | --- |
| `github` | 16 | Android 4.1 (Jelly Bean) | The APKs published from this repository |
| `playstore` | 21 | Android 5.0 (Lollipop) | Google Play builds only |

**Minimum version for normal connection and use: Android 9 (API 28).** `minSdk 16` (Android 4.1) is an install floor only: the ICCOA BLE discovery path needs Android 8.0 / API 26 or newer, and has only been verified on Android 9 and above — lower versions may install but will not connect.

The app is built against Android 16 (`compileSdk` / `targetSdk` 36). Some features degrade
gracefully below their API floor — the last-frame placeholder needs Android 8.0 / API 26 and is
simply skipped on older versions — so "supported" means the app installs and runs, not that every
optional feature is available.

A phone that supports ICCOA CarLink is required: Xiaomi CarWith, OPPO Car+ 车联, vivo Jovi
InCar, or an equivalent screen-mirroring entry in Settings. This is not Android Auto and not
Apple CarPlay.

See the [installation guide](docs/INSTALL.md), including permissions and installation routes.
APK installation must be allowed by your head unit. **Set up while parked.**

## Build

Requires JDK 21, Android SDK 36, NDK `29.0.14206865`, and CMake `3.22.1`.
Set `ANDROID_HOME` or an untracked `local.properties` with `sdk.dir=...`.

JDK 21 is a hard requirement, not a preference: `gradle/gradle-daemon-jvm.properties` pins
`toolchainVersion=21`, because Kotlin 1.9.22 cannot parse the four-part version string of a newer
JDK (on JDK 25 the build dies with `IllegalArgumentException: 25.0.4.1`). Any build machine — local
or runner — has to be able to provide a JDK 21, or the daemon JVM criteria must be regenerated with
`gradlew updateDaemonJvm --jvm-version=<available LTS>`.

```sh
./gradlew :app:testGithubDebugUnitTest :app:assembleGithubDebug :app:assembleGithubRelease
```

APKs are under `app/build/outputs/apk/github/`.

### The CarWith / CarLink protocol layer is not in this repository

ICCOA CarLink — the protocol behind CarWith, Car+ and Jovi InCar — is consumed as a prebuilt
SDK that is **absent from git** (see [app/libs/README.md](app/libs/README.md)). The compile-time
half of it is a signature-only stub jar, `app/stubs/icar-sdk-stubs.jar`, which *is* committed —
it is used for type checking and never enters the APK.

Without the SDK dex the build still succeeds, but the resulting APK has no CarWith support.
When the SDK dex is present, `injectIccoaDex` appends it to the packaged APK as the next free
`classesN.dex`, then zipaligns and re-signs, because writing to the zip invalidates whatever
AGP signed. The task is a finalizer and therefore idempotent: it removes any previously
injected copy that is byte-identical to the SDK dex before appending, so repeated builds do not
inflate the APK.

### Signing

Release builds are signed when an untracked `key.properties` provides:

```properties
storeFile=/absolute/path/to/your-release-keystore.jks
storePassword=YOUR_PRIVATE_PASSWORD
keyAlias=YOUR_KEY_ALIAS
keyPassword=YOUR_PRIVATE_PASSWORD
```

`storeFile` may be relative to either the repository root or the `app/` module; both locations
are tried. Never commit signing keys or passwords. Your self-built APK will not upgrade a
public release unless it is signed with the same key.

### Application IDs

| Build | Application ID | Label |
| --- | --- | --- |
| Release | `com.miauto.app` | MiAuto |
| Debug (coexist) | `com.miauto.app.debug` | MiAuto |

The debug ID lets a test build sit next to a stable install on the same head unit.
Only the `github` flavor is covered by this repository's CI.

## Website

The static download page lives under `site/` and is generated by `scripts/build_site.py`.
Edit `site/content.json` and the `BASE` / `REPO` / `VERSION` constants near the top of that
script, then run:

```sh
python3 scripts/build_site.py
```

Do not hand-edit `site/*/index.html` — the next build overwrites them.
GitHub Actions deploys only `site/` to GitHub Pages.

## Credits and license

MiAuto is built on [DiAuto Pro](https://github.com/zutaozhong-hash/DiAuto-Pro), an independent
fork of [DiAuto](https://github.com/shihabal3amri/DiAuto), which is an independent fork of
[Open Headunit](https://github.com/andreknieriem/open-headunit), based on work by its
contributors and [Michael Reid](https://github.com/mikereidis/headunit).

MiAuto is licensed **AGPL-3.0**. See [LICENSE](LICENSE) and the original copyright notices in
`COPYRIGHT_MICHAEL_REID_GPLv3AFFERO.txt`. This repository contains the source for the
published app.

This is an independent community project. It is **not affiliated with, authorised by or
endorsed by Xiaomi, OPPO, vivo, ICCOA, Google or BYD**. Android Auto, CarWith, Car+, Jovi InCar
and all product and company names mentioned are trademarks of their respective owners.
