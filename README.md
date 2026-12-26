# TG Accessible

An unofficial, accessibility-focused fork of the [Telegram for Android](https://github.com/DrKLO/Telegram) client.

> This is **not** the official Telegram app. It is an independent fork and is not affiliated with or endorsed by Telegram.

## Features

- Screen-reader (TalkBack) friendly chat list actions, ordered so the most common one comes first:
  - **Mark as read / unread** is the first action
  - **Chat preview** is the last action
- Accessibility actions for messages (reply, copy, forward, delete, pin, save to gallery)
- Stable TalkBack focus for live call captions

## Download

Grab the latest signed APK from the [Releases](../../releases) page.

- Package name: `com.tgaccessible.messenger` — installs alongside other Telegram builds
- Minimum Android: 6.0 (API 23)

## Install

1. Download the APK from Releases.
2. Open it and allow installation from unknown sources if your device asks.
3. Sign in with your own Telegram account.

> Because the app is signed with its own key, updates must always be installed over a build signed with the **same** key. Uninstall other TG Accessible builds signed with a different key before installing.

## Build

**Requirements:** JDK 17+, Android SDK 36, Android NDK 27.2.12479018, CMake 3.22.1.

1. Clone with submodules:
   ```bash
   git clone --recursive --shallow-submodules https://github.com/ilyas-mulyukov/Telegram.git
   ```
2. Put your own signing keystore at `TMessagesProj/config/release.keystore`.
3. Put the signing credentials **outside** the repository, in your user-level `~/.gradle/gradle.properties`:
   ```properties
   RELEASE_STORE_PASSWORD=...
   RELEASE_KEY_ALIAS=...
   RELEASE_KEY_PASSWORD=...
   ```
4. Set your own `api_id` / `api_hash` in
   `TMessagesProj/src/main/java/org/telegram/messenger/BuildVars.java`.
5. Build the release APK:
   ```bash
   ./gradlew :TMessagesProj_App:assembleAfatRelease
   ```
   Output: `TMessagesProj_App/build/outputs/apk/afat/release/app.apk`

## Release automation

Pushing a tag like `vX.Y.Z` triggers `.github/workflows/release.yml`, which builds the release APK on GitHub Actions and attaches it to the GitHub Release. The signing keystore and its passwords are read from repository **Actions secrets** (`KEYSTORE_BASE64`, `RELEASE_STORE_PASSWORD`, `RELEASE_KEY_ALIAS`, `RELEASE_KEY_PASSWORD`).

## Security notes

`api_id` / `api_hash` are compiled into the app and the source — as with any open-source Telegram client, they are effectively public. The signing keystore, however, must be kept private.

## Credits & license

Based on Telegram for Android by Telegram FOSS / Nikolai Kudashov. Licensed under [GNU GPL v2](LICENSE) or later.

API manuals: https://core.telegram.org/api
