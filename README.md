# Hafezi Quran (`com.safwan.hifzquran`)

An offline-first **Hafezi Quran** Android application and web reader featuring crisp 15-line Quran pages, fast Para & Page navigation, and automatic reading progress persistence in a clean minimalist interface.

🌐 **Live Web Reader (GitHub Pages):** [https://sayedmdsafwan.github.io/HifzQuran/](https://sayedmdsafwan.github.io/HifzQuran/)  
📦 **Latest Release:** [v2.0.7](https://github.com/sayedmdsafwan/HifzQuran/releases/tag/v2.0.7)

---

## Features

- **100% Offline Android App** — All 610 Quran page assets (`pages/002.webp`–`611.webp`) are bundled locally inside the APK (`noCompress 'webp'`), requiring no internet connection.
- **Minimalist Reader UI** — Clean emerald-and-alabaster interface designed strictly around distraction-free reading with keep-screen-on support while reading.
- **Clean Mobile Right-Left Swipe & Desktop PDF View** — Fast GPU-composited horizontal RTL swipe (`translate3d`) on mobile supporting rapid consecutive swipes with clearer zoomed Arabic pages, and continuous vertical reading with mouse/keyboard zoom (`Ctrl +/-/0`, `Ctrl+wheel`, drag-to-pan) on desktop.
- **Compact Keyboard-Aware Para & Page Jump** — Non-scrollable, centered Para (1–30) and Page lookup accessible from both Home and the centered Reader `Para # · Page #` pill; always focuses Para first, auto-advances to Page, and stays cleanly centered above the mobile keyboard.
- **Fast Prioritized Surah, Para & Page Navigation** — Fast search across all 114 Surahs and 30 Paras with instant target-first page loading, idle slot pre-building, and smooth alabaster-to-page transitions.
- **Last Read Page Memory** — Automatically remembers your last read page and highlights your current Para and Surah.
- **High-Resolution Supersampled Splash & App Icons** — Ultra-sharp 4×/8× linear-light supersampled splash screen (`ic_splash_logo`), adaptive foreground, monochrome (Android 13+), PWA, and legacy launcher icons featuring an open Mushaf silhouette in deep emerald `#0F6B4F`.
- **Installable Offline PWA** — Works directly from GitHub Pages with offline Service Worker caching and Home Screen install support.

---

## App Details

| Property | Value |
| --- | --- |
| **App Name** | Hafezi Quran |
| **Package ID** | `com.safwan.hifzquran` |
| **Version** | `2.0.7` (`versionCode 13`) |
| **Min SDK** | Android 8.0 (API 26) |
| **Target SDK** | Android 17 (API 37) |

---

## Download & Install

1. Go to the [v2.0.7 Release](https://github.com/sayedmdsafwan/HifzQuran/releases/tag/v2.0.7) page.
2. Download `HifzQuran-v2.0.7.apk`.
3. Install it on your Android device (enable *Install from unknown sources* if prompted).

---

## Build from Source

```powershell
$env:ANDROID_HOME = "C:\Users\Safwan\AppData\Local\Android\Sdk"
$env:JAVA_HOME = "C:\Users\Safwan\AppData\Local\Java\jdk-17.0.21.1+2"
gradle.bat assembleRelease --no-daemon
```
