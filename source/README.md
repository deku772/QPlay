# MiAuto (iCAR03 Edition)

**Put Xiaomi CarWith, OPPO Car+ 车联, vivo Jovi InCar — any ICCOA CarLink phone — on your car's head unit. Wirelessly.**

**MiAuto runs on the head unit.** It advertises itself as an ICCOA CarLink-capable car, pairs with a phone that already has CarWith / Car+ / Jovi InCar, and mirrors that phone's screen. The phone keeps using its own maps, music and calls — nothing is installed on the phone, and the car needs no companion account, dongle, cable, root or firmware change.

This build is tailored for the **iCAR 03** head unit. See [iCAR 03 notes](#icar-03-notes) — the connection mode, hotspot handling and bundled hotspot tool are specific to this car.

> Built on [DiAuto Pro](https://github.com/zutaozhong-hash/DiAuto-Pro) → [DiAuto](https://github.com/shihabal3amri/DiAuto) → [Open Headunit](https://github.com/andreknieriem/open-headunit). The car-side shell, settings tree and BYD cluster / HUD outputs come from that lineage; the phone protocol was replaced with ICCOA CarLink. See [Credits and license](#credits-and-license).

[Downloads & install](https://gitee.com/guo-zhc/MiAuto/releases) · [Issues](https://gitee.com/guo-zhc/MiAuto/issues) · [简体中文](README.zh-CN.md)

## Version

Current release: **`0.2.9.5`** (`versionCode 50`), published from the `github` flavor as `com.miauto.app_0.2.9.5.apk`.

Full history: [`CHANGELOG.md`](CHANGELOG.md).

### What's new

- **0.2.9.5 — green status bar over projection fixed.** The projection page now uses a transparent system-bar theme; leaving it restores the normal skin colour.
- **0.2.9.4 — home screen actions reorganised.** The three primary actions — **Settings**, **Check for updates**, **Car home** — now sit together in one equal-width row below the IP / phone-setup cards; none is stranded in the top-right or right half. The update checker has a first-class home-screen button.
- **0.2.9.3 — hotspot tool v1.0 bundled.** The offline `com.icar03.hotspot` tool now ships with an "Open system hotspot settings" button, matching the one on MiAuto's home screen. Home layout follows a consistent spec (8 dp grid, full-width info cards, uniform control heights).
- **0.2.9.2 — head-unit IP on screen, advisory hotspot notices, phone setup guide.** Home shows the current WiFi (station) IP with adb port `5555`. Hotspot notices are advisory only — no mode blocks the connection. Two phone guides (OPPO / generic and Xiaomi CarWith) were added, plus a warning in Connection setup for iCAR 03. The unused Diagnostics entry was removed.
- **0.2.9.1 / 0.2.9 — wired-mode and projection fixes.** Unplugging USB no longer hangs the projection page; every advertising exit is gated so wired mode stays silent; new "Waiting for USB cable" state; 2K default cast resolution with a 30/60 fps shortcut.

## iCAR 03 notes

This fork is developed and verified on the iCAR 03 head unit. Four things are specific to it:

1. **Use Wi-Fi Direct (WiFi 直连), not the car hotspot, for wireless projection.** This head unit cannot connect to the car hotspot wirelessly yet — Connection setup shows this warning when "Car hotspot" is selected. Support is pending a later update.
2. **The head unit's own IP is always on screen.** The home card shows the current WiFi station IP as `<ip>:5555`, so you can run `adb connect <ip>:5555` without a separate tool. If WiFi is disconnected it says so instead of showing a stale address.
3. **A bundled "hotspot off" tool** (`com.icar03.hotspot`, v1.0) is distributed inside the APK (assets → install on tap). It closes the car hotspot without you leaving the app. Because head-unit ROMs differ, an **"Open system hotspot settings"** button sits next to it as a manual fallback — the tool and MiAuto now share the same two-button pair.
4. **You must turn the car hotspot off for Wi-Fi Direct.** Hotspot and Wi-Fi Direct share the radio on this unit; with the hotspot on, projection will not connect. The notice on the home screen is advisory only — it never blocks the connection, so you decide. In "Car hotspot" mode an on hotspot is the expected state and the notice reflects that.

### Connecting a phone

On the home screen you'll find a **phone setup guide** with the two common paths:

- **OPPO / generic wireless:** turn on phone Bluetooth → pair with the car → turn the car hotspot off → wireless connection is ready.
- **Xiaomi CarWith:** open phone Settings → Connection & sharing / Connection & prompts → pair with the car over Bluetooth → turn the car hotspot off → ready to use.

In principle any Android phone can connect to this head unit. Normal first pairing needs no button on the car side: the phone finds the car, a 6-digit code appears on the head unit and is confirmed on the phone.

## Features

- Wireless ICCOA CarLink reception (Xiaomi CarWith, OPPO Car+, vivo Jovi InCar and others); the phone stays in a pocket or on a charger.
- Wired (USB AOA) mode as a strict alternative to wireless — switching tabs tears down the current channel so the two never fight.
- Automatic pairing code with a 30-second re-advertise watchdog; a manual refresh button on the home screen retries immediately.
- Cast resolution (2K / 1080p) and frame rate (30 / 60 fps) shortcuts on the home screen.
- In-app **update checker**: checks the Gitee release page and offers to download and install, with a SHA-256 check and signature verification. Shown on the home screen and in Settings.
- Bundled hotspot-off tool plus a system hotspot-settings fallback.
- Head-unit IP:5555 shown for adb access.
- Full settings tree (connection, display, video, input, audio, backup, reset) — the unused Diagnostics entry was removed.
- Instrument cluster mirror and windshield HUD navigation for cars that expose those areas (experimental, off by default, not verified with this fork's protocol stack).
- English and Simplified Chinese UI; own package and signing key so it coexists with other receiver apps.

## Install / upgrade

1. Download `com.miauto.app_0.2.9.5.apk` from [Releases](https://gitee.com/guo-zhc/MiAuto/releases).
2. **Uninstall any older MiAuto version first.** Release builds are signed with the project key; self-built APKs or builds signed with a different key cannot upgrade over an installed release — Android will refuse with "app not installed". Uninstalling also avoids stale settings from older forks. Your phone pairing is re-created on first launch (the car advertises again automatically).
3. Allow installation of APKs from unknown sources on the head unit, then install.
4. Open MiAuto and set up while parked. Pick **Wi-Fi Direct** on iCAR 03.

The app can also update itself: tap **Check for updates** on the home screen (or in Settings). It downloads from Gitee, verifies SHA-256 and signature, then installs via root / Shizuku if available or the system installer otherwise (you may need to grant "install unknown apps" once).

Minimum Android for a working connection: **Android 9 (API 28)**. `minSdk 16` is an install floor; ICCOA BLE discovery needs Android 8.0+ and has only been verified on 9+. Built against Android 16 (`compileSdk` / `targetSdk` 36).

Verified on: iCAR 03 head unit; HUAWEI ABR-AL60 (Android 12, arm64); Xiaomi Pad 23043RP34C (Android 14, arm64); Newland NLS-MT9055-GL (Android 11, arm64). Instrument cluster / HUD paths and production BYD head units are not verified with this fork. See [installation guide](docs/INSTALL.md). **Set up while parked.**

## Build

Requires **JDK 21** (pinned by `gradle/gradle-daemon-jvm.properties`), Android SDK 36, NDK `29.0.14206865`, CMake `3.22.1`. Set `ANDROID_HOME` or an untracked `local.properties` (`sdk.dir=...`).

```sh
./gradlew :app:testGithubDebugUnitTest :app:assembleGithubDebug :app:assembleGithubRelease
```

Output: `app/build/outputs/apk/github/`.

**The ICCOA SDK dex is not in git** (see [app/libs/README.md](app/libs/README.md)); a signature-only stub jar is committed in `app/stubs/`. Without the dex the build succeeds but CarWith is unavailable. When present, `injectIccoaDex` appends it as a new `classesN.dex`, then zipaligns and re-signs.

Release signing uses an untracked `key.properties` (`storeFile`, `storePassword`, `keyAlias`, `keyPassword`). Never commit keys. A self-built APK signed with a different key will not upgrade a public release.

| Build | applicationId | Label |
| --- | --- | --- |
| Release | `com.miauto.app` | MiAuto |
| Debug | `com.miauto.app.debug` | MiAuto |

## Download site

Static pages under `site/` are generated by `scripts/build_site.py` — edit `site/content.json` and the `BASE` / `REPO` / `VERSION` constants, then run `python3 scripts/build_site.py`. Do not hand-edit `site/*/index.html`.

## Credits and license

Built on [DiAuto Pro](https://github.com/zutaozhong-hash/DiAuto-Pro) → [DiAuto](https://github.com/shihabal3amri/DiAuto) → [Open Headunit](https://github.com/andreknieriem/open-headunit), based on work by their contributors and [Michael Reid](https://github.com/mikereidis/headunit). Licensed **AGPL-3.0** — see [LICENSE](LICENSE).

Independent community project. **Not affiliated with, authorised by or endorsed by Xiaomi, OPPO, vivo, ICCOA, Google, BYD or Chery.** All product and company names are trademarks of their respective owners.
