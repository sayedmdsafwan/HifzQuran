<div align="center">

# 📖 Hafezi Quran

**Minimalist offline 15-line South Asian Hafezi Quran reader for Android & iPhone.**

<img alt="Platform" src="https://img.shields.io/badge/platform-Android%20%26%20iOS%20(PWA)-3DDC84?style=flat-square&logo=android&logoColor=white">
<img alt="min SDK" src="https://img.shields.io/badge/min%20SDK-26%20(Android%208.0)-0F6B4F?style=flat-square">
<img alt="target SDK" src="https://img.shields.io/badge/target%20SDK-37%20(Android%2017)-0F6B4F?style=flat-square">
<img alt="Offline" src="https://img.shields.io/badge/works-100%25%20offline-8C8371?style=flat-square">
<img alt="Latest release" src="https://img.shields.io/github/v/release/sayedmdsafwan/HifzQuran?style=flat-square&color=0F6B4F">

<br><br>

<a href="https://sayedmdsafwan.github.io/HifzQuran/">
  <img alt="Open Web Reader (iPhone & Android)" src="https://img.shields.io/badge/%F0%9F%8C%90%20Open%20Web%20App%20(iPhone%20%26%20Android)-0F6B4F?style=for-the-badge" height="42">
</a>
&nbsp;&nbsp;
<a href="https://github.com/sayedmdsafwan/HifzQuran/releases/latest/download/HifzQuran-v2.0.8.apk">
  <img alt="Download Android APK" src="https://img.shields.io/badge/%E2%AC%87%20Download%20APK-147D5B?style=for-the-badge&logo=android&logoColor=white" height="42">
</a>

<br>

[🏠 Safwan Apps Homepage](https://sayedmdsafwan.github.io/) · [🌐 Direct Web Reader (PWA)](https://sayedmdsafwan.github.io/HifzQuran/) · [All releases](https://github.com/sayedmdsafwan/HifzQuran/releases) · [Report a bug](https://github.com/sayedmdsafwan/HifzQuran/issues)

</div>

---

An offline-first **Hafezi Quran** (`com.safwan.hifzquran`) Android application and installable web reader featuring crisp 15-line Quran pages, fast Surah, Para & Page navigation, and automatic reading progress persistence in a clean minimalist interface.

## ✨ Features

- **100% Offline Android App** — All 610 Quran page assets (`pages/002.webp`–`611.webp`) are bundled locally inside the APK (`noCompress 'webp'`), requiring no internet connection.
- **Minimalist Reader UI** — Clean emerald-and-alabaster interface designed strictly around distraction-free reading with automatic Keep-Screen-On while reading (zero-permission native Android bridge + Web Wake Lock in the PWA).
- **Clean Mobile Right-Left Swipe & Desktop PDF View** — Ultra-smooth GPU-composited horizontal RTL swipe (`translate3d`) on mobile with zero-reflow transition starts, deferred post-swipe prefetching, idle neighbor preloading, and tighter memory eviction, plus continuous vertical reading with mouse/keyboard zoom (`Ctrl +/-/0`, `Ctrl+wheel`, drag-to-pan) on desktop.
- **Compact Keyboard-Aware Para & Page Jump** — Non-scrollable, centered Para (1–30) and Page lookup accessible from both Home and the centered Reader `Para # · Page #` pill; always focuses Para first, auto-advances to Page, and stays cleanly centered above the mobile keyboard.
- **Fast Prioritized Surah, Para & Page Navigation** — Fast search across all 114 Surahs and 30 Paras with instant target-first page loading, idle slot pre-building, and smooth alabaster-to-page transitions.
- **Last Read Page Memory** — Automatically remembers your last read page and highlights your current Para and Surah.
- **High-Resolution Supersampled Splash & App Icons** — Ultra-sharp 4×/8× linear-light supersampled splash screen (`ic_splash_logo`), adaptive foreground, monochrome (Android 13+), PWA, and legacy launcher icons featuring an open Mushaf silhouette in deep emerald `#0F6B4F`.
- **Installable Offline PWA** — Works directly from GitHub Pages with split app-shell and persistent page Service Worker caches (so previously read pages survive app updates), full orientation support, and Home Screen install support for both iPhone and Android.

---

## 📲 Download & Install

Browse all apps on the **[Safwan Apps Homepage](https://sayedmdsafwan.github.io/)**, or use Hafezi Quran directly below:

### Option 1: Installable Web App — iPhone & Android (Zero Warnings)
- **Direct link:** [https://sayedmdsafwan.github.io/HifzQuran/](https://sayedmdsafwan.github.io/HifzQuran/)
- **Android (Chrome):** Open the link and tap **Install App** at the bottom for a 1-tap home-screen install.
- **iPhone / iPad (Safari):** Open the link, tap **Share → Add to Home Screen** — pages cache automatically as you read for smooth offline access.

### Option 2: Native Android APK (All 610 Pages Bundled Offline)
1. Download the [latest signed release APK](https://github.com/sayedmdsafwan/HifzQuran/releases/latest/download/HifzQuran-v2.0.8.apk) (or visit [All Releases](https://github.com/sayedmdsafwan/HifzQuran/releases)).
2. Install it on your Android device (enable *Install unknown apps* if prompted).

---

## 📱 App Details

| Property | Value |
| --- | --- |
| **App Name** | Hafezi Quran |
| **Package ID** | `com.safwan.hifzquran` |
| **Version** | `2.0.8` (`versionCode 14`) |
| **Min SDK** | Android 8.0 (API 26) |
| **Target SDK** | Android 17 (API 37) |

---

## 🛠 Build from Source

```powershell
$env:ANDROID_HOME = "C:\Users\Safwan\AppData\Local\Android\Sdk"
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
.\gradlew.bat assembleRelease --no-daemon
```

> **For Developers & AI Agents:** See [`AGENTS.md`](./AGENTS.md) for the complete architecture map, `main` vs `gh-pages` branch workflow, 610-page offline bundling notes, unified `SafwanApps` release signing, and verification checklist.

---

<div align="center">
<sub>Made by <strong>Md. Safwan</strong> · <a href="https://sayedmdsafwan.github.io/"><strong>Safwan Apps Hub</strong></a> · <a href="https://github.com/sayedmdsafwan/SalatTime">Salat Time</a> · <a href="https://github.com/sayedmdsafwan/QuranKPI">Quran KPI</a> · <a href="https://github.com/sayedmdsafwan/SafwanExp">Safwan Exp</a> · <a href="https://github.com/sayedmdsafwan/Fuel-Metrics">Fuel Metrics</a></sub>
</div>
