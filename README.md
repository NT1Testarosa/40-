# Wi-Fi 40 MHz Controller

Android app prototype for Redmi Pad SE / Android 15.

## Important limitation
Android's public Wi-Fi APIs do not let an ordinary third-party app force the 2.4 GHz channel width to 40 MHz. Shizuku shell access is not equivalent to root and does not guarantee permission to modify vendor Wi-Fi driver settings.

This app provides one large action button and explains the limitation rather than claiming that a change succeeded when it cannot verify one.

## Build
GitHub Actions builds a debug APK on every push and via **Actions → Android APK → Run workflow**. Download the `app-debug.apk` artifact from the completed run.
