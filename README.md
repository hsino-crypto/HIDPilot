# HIDPilot — Bluetooth Remote for Android TV

[![Android CI](https://github.com/hsino-crypto/HIDPilot/actions/workflows/hidpilot-android-ci.yml/badge.svg)](https://github.com/hsino-crypto/HIDPilot/actions/workflows/hidpilot-android-ci.yml)

HIDPilot turns an Android phone into a Bluetooth HID remote for compatible Android TV devices and streaming boxes. The receiving TV or streaming device does not need a companion app, but it **must support Bluetooth HID host input**.

> **Project origin:** HIDPilot is an independently modified derivative of **BT Remote** by **Atharok**. It is not an official Atharok product and is not affiliated with the original developer. The upstream GPL-3.0 license and notices are retained.

## Download — latest public release

**HIDPilot v1.13.0**

- **[Download APK](https://github.com/hsino-crypto/HIDPilot/releases/download/v1.13.0/HIDPilot-v1.13.0.apk)** — install directly on a compatible Android phone.
- **[View release notes and all downloads](https://github.com/hsino-crypto/HIDPilot/releases/tag/v1.13.0)**.
- **AAB** — included for a future Google Play submission. It is not intended for direct installation.

GitHub also displays **Source code (zip)** and **Source code (tar.gz)** on the release page. Those are source-code archives, not Android installers.

## Features

- Bluetooth HID remote control.
- Directional navigation and common remote buttons.
- Integrated mouse and media controls.
- Three separately saved profiles: **Basic**, **Media**, and **Simple**.
- Customize visible buttons and reorder them.
- English and Arabic interface.
- No companion app required on the TV or streaming device.

## Requirements and compatibility

- Android 9 (API 28) or newer on the phone.
- The receiving TV or streaming device must support Bluetooth HID host input.
- Compatibility varies by device manufacturer and Bluetooth implementation. Not every smart TV or streaming box supports Bluetooth HID.

## Install and connect

1. Download the APK from the release link above.
2. Open the downloaded APK on your Android phone and approve installation when Android asks.
3. Open HIDPilot and grant the Bluetooth permissions it requests.
4. Follow the connection and pairing instructions shown in the app.

## Community & Discussions

Have a question, want to share your testing experience, or suggest an improvement? Join the HIDPilot community.

- **[Join HIDPilot Discussions](https://github.com/hsino-crypto/HIDPilot/discussions)** — ask questions and exchange ideas.
- **[Share a device compatibility test](https://github.com/hsino-crypto/HIDPilot/discussions/categories/show-and-tell)** — tell us which devices you tested and how they performed.

مرحبًا بك في مجتمع HIDPilot! يمكنك طرح الأسئلة ومشاركة تجاربك واقتراح التحسينات.

**ملاحظة:** استخدم GitHub Issues للإبلاغ عن الأعطال التقنية.
## Report a problem

Found a connection issue, an unresponsive button, or another bug?

**[Report a bug](https://github.com/hsino-crypto/HIDPilot/issues/new?template=bug_report.yml)**

You can write your report in **English or Arabic**. Please include your phone model, Android version, and the TV or streaming-device model. Do not post passwords, private keys, or other sensitive information.

## Build and source

- Application ID: `com.hsino.hidpilot`
- Technology: Kotlin, Jetpack Compose, and Android Bluetooth HID.
- The public repository runs an automated Android build and unit tests through GitHub Actions.

## Privacy

The v1.13.0 Android manifest does not request the Android `INTERNET` permission, and the current release does not include an advertising SDK. Bluetooth and related Android permissions are used for device discovery, connection, and remote-control functions.

## License and acknowledgements

HIDPilot is distributed under the **GNU General Public License v3.0 (GPL-3.0)**. It is an independently modified derivative of [BT Remote by Atharok](https://gitlab.com/Atharok/BtRemote). See [LICENSE](LICENSE) for the full license text and retained notices.
