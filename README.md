# HIDPilot — Bluetooth TV Remote

<p align="center">
  <strong>A Bluetooth HID remote control for compatible Android TV devices.</strong>
</p>

HIDPilot turns an Android phone into a Bluetooth remote for a compatible TV or streaming device. It uses the Bluetooth HID profile, so the receiving device does not need a companion app installed.

> **Project origin:** HIDPilot is an independently modified derivative of **BT Remote** by **Atharok**. It is not an official Atharok product and is not affiliated with the original developer. The original project and its GPL-3.0 license notices are retained; see [LICENSE](LICENSE).

## Features

- Bluetooth HID remote control for compatible TVs and streaming devices.
- Directional navigation and common remote-control buttons.
- Integrated mouse control and media controls.
- Three separately saved remote profiles: **Basic**, **Media**, and **Simple**.
- Customize the visible buttons and reorder them to suit your layout.
- English and Arabic interface.
- No companion app is required on the TV.

## Compatibility

- Android 9 (API 28) or newer on the phone.
- The TV or streaming device must support Bluetooth HID host input.
- Compatibility depends on the receiving device's Bluetooth implementation. Not every TV or streaming device supports Bluetooth HID.

## Download

The **Releases** page is the intended place for public APK downloads:

[View HIDPilot releases](https://github.com/hsino-crypto/HIDPilot/releases)

- **APK** is for installing and testing on an Android phone.
- **AAB** is an Android App Bundle intended for Google Play distribution; it is not installed directly like an APK.

Only install builds obtained from a release published by this repository.

## Build information

- Application ID: `com.hsino.hidpilot`
- Technology: Kotlin, Jetpack Compose, and Android Bluetooth HID.
- The signed release workflow is maintained separately from the stable `main` branch while release preparation is in progress.

## Privacy

The current HIDPilot build does not include advertising SDKs and does not declare the Android Internet permission in its app manifest. Bluetooth and related Android permissions are used to discover, connect to, and communicate with supported devices.

## License and acknowledgements

HIDPilot is distributed under the **GNU General Public License v3.0 (GPL-3.0)**. The source is derived from [BT Remote by Atharok](https://gitlab.com/Atharok/BtRemote), and the upstream license and notices are retained in this repository.

Because this is a modified derivative, changes are maintained as a separate project and should not be mistaken for releases made by the upstream author.

See [LICENSE](LICENSE) for the full license text.
