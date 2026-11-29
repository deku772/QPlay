# MiAuto

[简体中文](README.md)

MiAuto turns a car head unit into an **ICCOA CarLink receiver**: it mirrors Xiaomi CarWith, OPPO Car+, vivo Jovi InCar and other ICCOA-capable phones onto the car screen. Nothing is installed on the phone, and the head unit needs no root, custom firmware or extra hardware.

This repository is the **iCAR 03** head-unit edition.

Current version: **0.3.3** (versionCode 57)

## Download & install

- [Gitee Releases](https://gitee.com/deku772/MiAuto/releases)
- If Android reports a signature mismatch, uninstall the old build first and install again (the signing key changed in early releases).
- **Check for updates** only downloads and verifies the APK, then opens the **system package installer** for you to confirm. It never installs silently.

## Connection modes

### Wi-Fi Direct (recommended)

- Best compatibility: Xiaomi CarWith, OPPO Car+ and vivo Jovi InCar all support it; **OPPO supports only this mode**.
- Turn the car hotspot **off** before connecting: hotspot and Wi-Fi Direct share the radio, and Direct may fail while the hotspot is on.
- Wireless Direct has an inherent 100-300 ms interaction latency when scrolling lists or maps, imposed by the ICCOA wireless stack.

### Car hotspot (fallback)

- Requires a phone that can join the car hotspot automatically: CarWith joins over Bluetooth after pairing, with no manual Wi-Fi step.
- Use the bundled hotspot control tool (v1.4) to open and **pin** the hotspot; the name and password are restored after a car reboot. Wi-Fi and hotspot can run together.
- The car may stay offline; the phone falls back to mobile data.
- Note: some phones (e.g. OPPO Car+) turn Wi-Fi off while connecting and therefore only work with Wi-Fi Direct.
- MiAuto never toggles the hotspot - it stays under your control.

### USB cable

- Plug in to connect, unplug to return to standby. The smoothest and most reliable mode.
- Best for long sessions or latency-sensitive use.

## Features

- Wireless and USB (AOA) ICCOA CarLink reception (CarWith, Car+, Jovi InCar, ...).
- Automatic pairing code, 30-second re-advertise watchdog, manual refresh on the home screen.
- 2K / 1080p cast resolution and 30 / 60 fps shortcuts.
- Head-unit IP:5555 on the home screen for `adb connect`.
- Bundled hotspot control tool that opens system hotspot settings and can pin the hotspot.
- In-app update check: a downloaded version is reused instead of downloaded again, then the system installer is opened.
- Full settings tree (connection, display, video, input, audio, backup/reset); English and Simplified Chinese UI.

## Build

Requires JDK 21 and the Android SDK:

```bash
cd source
./gradlew assembleGithubDebug      # debug build
./gradlew assembleGithubRelease    # signed release build
```

Artifacts: `source/app/build/outputs/apk/github/{debug,release}/`.

## Layout

| Path | Contents |
|------|----------|
| `source/` | Android project for the head unit |
| `decompiled-sdk/` | Decompiled reference of the car `icar-sdk.dex` |
| `docs/` | Adaptation notes and design evaluations |
| `releases/` | SHA-256 checksums of released APKs (APKs live in Releases) |
| `tools/` | Release and self-check scripts |

This repository contains upstream code under the GPL; see [LICENSE](LICENSE) for the full text.
