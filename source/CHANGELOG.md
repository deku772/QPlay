# MiAuto 0.1.8.1 — 2026-10-18

- Fixed a frozen picture after switching back and forth between the projection screen and the rest of the app in quick succession: the deferred re-bind posted on return kept running after the page was left, re-attaching the cast to a surface that was about to be destroyed, and the pause that followed then failed and made the SDK rebuild the decoder (which waits for the phone's next keyframe). The re-bind now runs only while the page is really in the foreground and is cancelled on leave; as a safety net, one re-bind is forced if no picture arrives for about 8 seconds.
- After coming back to the projection screen, the last frame is kept until the phone really delivers a new one. The placeholder is now removed when the projected surface actually shows a picture, not when a timer expires, so there is no maximum hold time left to run out. Until now, a phone that was asleep or sitting on its launcher stopped encoding, the placeholder was dropped on schedule, and the blank surface below it showed through.
- The "restoring the picture" notice is dismissed together with the placeholder at that moment.
- A link dropped by the network now removes the placeholder at once, so the previous session's picture is not left on the screen.
- The last-frame placeholder is cached at the projected picture's native resolution instead of being downscaled, so the first frame on the way back is no longer soft: a 2880x1800 picture used to be stored as 1920x1200 and then stretched 1.5x to fill the screen. If memory is tight the capture falls back to half size, and only gives up on the placeholder if even that fails.
- Resolution and screen density are now read from the system at run time; no screen width or height is hardcoded any more. The negotiated size used to default to 1920x720 and the reported DPI was a fixed 320 with the physical/logical roles inverted, so on a head unit with a different panel the phone encoded for the wrong canvas (stretched picture, offset touches). When the values cannot be read the link retries instead of falling back to a "typical" number, and nothing is cached — every call asks the system again.

# MiAuto 0.1.8 — 2026-10-17

- Coming back to the projection screen no longer shows a black gap: the last frame is kept while the surface is re-attached, and the live picture fades in over it. What is left of the gap depends on when the phone next encodes a frame and cannot be removed from the car side.
- Steering-wheel media keys reach the phone again (previous / next track, play-pause), and a single press no longer sends two opposite actions.
- Disconnecting stays disconnected: the car stops advertising, so the phone cannot slip back in on its own. Links dropped by the network still reconnect automatically.
- Fixed "connected, the phone is playing, but the car is silent": audio focus is taken as soon as the session starts and is tracked per audio type.
- Low-end head units: a fallback legacy BLE advertiser, Wi-Fi Direct / local hotspot and USB pairing, and diagnostic report export that works down to Android 9.
- During projection the car holds a Wi-Fi low-latency lock and a partial CPU wake lock; the frame rate defaults to 30 fps on low-end head units.

Other head units and sustained performance are not guaranteed.

# MiAuto 0.1.1 — 2026-10-13

- Wording only; behaviour is identical to 0.1.0. ICCOA CarLink is a standard jointly initiated by Xiaomi, OPPO and vivo, so the home screen, the About and Support screens, the legal notice and the documentation now name Xiaomi CarWith, OPPO Car+ and vivo Jovi InCar together instead of Xiaomi alone.
- The legal notice on the home screen now also explains what ICCOA CarLink is: a jointly initiated in-car connectivity standard whose phone-side front ends are CarWith, Car+ and Jovi InCar.
- Added Traditional Chinese home-screen strings, which did not exist before, so a zh-TW device used to show the English ones.

# MiAuto 0.1.0 — 2026-10-13

- First MiAuto release: a head unit app that brings Xiaomi CarWith, OPPO Car+ and vivo Jovi InCar to the car, built on DiAuto Pro and Open Headunit.
- The phone protocol is ICCOA CarLink instead of Android Auto. The car pairs with a phone over Bluetooth and Wi-Fi (Wi-Fi Direct or a local hotspot), or over USB.
- Installs as its own package (com.miauto.app), so it can sit side by side with DiAuto on the same head unit.
- MiAuto branding throughout: a glass-style MA launcher icon and splash screen, its own app name, and its own About and Support screens.
- Car-friendly home screen showing the CarLink pairing code, with connection, diagnostics, auto-connect, display and performance, and permission settings.
- Diagnostic report export, automatic reconnect, and the inherited DiAuto and Open Headunit UI and theme.
- All inherited translations are available, including Simplified and Traditional Chinese.

Other head units and sustained performance are not guaranteed.
