# Hafezi Quran (`com.safwan.hifzquran`)

An offline-first **Hafezi Quran** Android application and web reader featuring crisp 15-line Quran pages, fast Surah & Para navigation, and automatic reading progress persistence.

🌐 **Live Web Reader (GitHub Pages):** [https://sayedmdsafwan.github.io/HifzQuran/](https://sayedmdsafwan.github.io/HifzQuran/)  
📦 **Latest Release:** [v1.0.0](https://github.com/sayedmdsafwan/HifzQuran/releases/tag/v1.0.0)

---

## Features

- **100% Offline Android App** — All Quran page assets are bundled locally inside the APK (`noCompress 'webp'`), requiring no internet connection.
- **15-Line Hafezi Mushaf Layout** — Clean, uniform-height pages optimized for mobile reading (107% mobile zoom) with smooth horizontal swipe navigation.
- **Surah & Para (Juz) Search** — Instant Surah and Para lookup with accurate page-centered jumping.
- **Last Read Page Memory** — Automatically saves your reading position so you can resume right where you left off.
- **Emerald & Gold Islamic Launcher Icon** — Adaptive + legacy launcher icons designed for modern Android devices.
- **Web Reader Included** — The exact same reader is hosted live via GitHub Pages.

---

## App Details

| Property | Value |
| --- | --- |
| **App Name** | Hafezi Quran |
| **Package ID** | `com.safwan.hifzquran` |
| **Version** | `1.0.0` (`versionCode 1`) |
| **Min SDK** | Android 5.0 (API 21) |
| **Target SDK** | Android 14 (API 34) |

---

## Download & Install

1. Go to the [v1.0.0 Release](https://github.com/sayedmdsafwan/HifzQuran/releases/tag/v1.0.0) page.
2. Download `HifzQuran-v1.0.0.apk`.
3. Install it on your Android device (enable *Install from unknown sources* if prompted).

---

## Build from Source

```powershell
$env:ANDROID_HOME = "C:\Users\Safwan\AppData\Local\Android\Sdk"
$env:JAVA_HOME = "C:\Users\Safwan\AppData\Local\Java\jdk-17.0.21.1+2"
gradle.bat assembleRelease --no-daemon
```
