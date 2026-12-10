# Hafezi Quran (`com.safwan.hifzquran`)

An offline-first **Hafezi Quran** Android application and web reader featuring crisp 15-line Quran pages, fast Para & Page navigation, and automatic reading progress persistence in a clean minimalist interface.

🌐 **Live Web Reader (GitHub Pages):** [https://sayedmdsafwan.github.io/HifzQuran/](https://sayedmdsafwan.github.io/HifzQuran/)  
📦 **Latest Release:** [v2.0.0](https://github.com/sayedmdsafwan/HifzQuran/releases/tag/v2.0.0)

---

## Features

- **100% Offline Android App** — All 610 Quran page assets (`pages/002.webp`–`611.webp`) are bundled locally inside the APK (`noCompress 'webp'`), requiring no internet connection.
- **Minimalist Reader UI** — Clean emerald-and-alabaster interface designed strictly around distraction-free reading with keep-screen-on support while reading.
- **Clean Mobile Right-Left Swipe & Desktop PDF View** — Smooth native horizontal RTL swipe on mobile (`scroll-snap`) and continuous vertical reading with mouse/keyboard zoom (`Ctrl +/-/0`, `Ctrl+wheel`, drag-to-pan) on desktop.
- **Centered Keyboard-Aware Para & Page Jump** — Instant Para (1–30) and Page lookup with smart range validation, accessible from both Home and the Reader title bar, shifting above the mobile keyboard only when overlapped.
- **Last Read Page Memory & 30 Paras List** — Automatically remembers your last read page and provides quick access to Paras 1–30.
- **Minimalist Emerald App Icon** — Custom vector adaptive, monochrome (Android 13+), and legacy launcher icons featuring an open Mushaf silhouette in deep emerald `#0F6B4F`.

---

## App Details

| Property | Value |
| --- | --- |
| **App Name** | Hafezi Quran |
| **Package ID** | `com.safwan.hifzquran` |
| **Version** | `2.0.0` (`versionCode 6`) |
| **Min SDK** | Android 5.0 (API 21) |
| **Target SDK** | Android 14 (API 34) |

---

## Download & Install

1. Go to the [v2.0.0 Release](https://github.com/sayedmdsafwan/HifzQuran/releases/tag/v2.0.0) page.
2. Download `HifzQuran-v2.0.0.apk`.
3. Install it on your Android device (enable *Install from unknown sources* if prompted).

---

## Build from Source

```powershell
$env:ANDROID_HOME = "C:\Users\Safwan\AppData\Local\Android\Sdk"
$env:JAVA_HOME = "C:\Users\Safwan\AppData\Local\Java\jdk-17.0.21.1+2"
gradle.bat assembleRelease --no-daemon
```
