# AGENTS.md — Hafezi Quran (`HifzQuran`)

> **Repository:** `https://github.com/sayedmdsafwan/HifzQuran`  
> **Live PWA:** `https://sayedmdsafwan.github.io/HifzQuran/` (GitHub Pages from `gh-pages` branch `/`)  
> **Safwan Apps Hub:** `https://sayedmdsafwan.github.io/`  
> **Owner:** Md. Safwan (`@sayedmdsafwan`)

---

## 1. Architecture & Core Invariants

Hafezi Quran (`com.safwan.hifzquran`) is a **100% offline** minimalist 15-line South Asian Hafezi Mushaf reader delivered as both a self-contained Android APK and an installable Cross-Platform PWA (Android Chrome & iOS Safari).

- **Android Shell:** Pure Android SDK `Activity` (Java 17). `minSdk 26`, `compileSdk 37`, `targetSdk 37`.
- **Bundled 610 Pages:** All 610 Quran page images (`app/src/main/assets/pages/002.webp`–`611.webp`) ship inside the APK with `noCompress 'webp'` for fast decoding and zero network dependency.
- **Branch Split (CRITICAL DIFFERENCE FROM OTHER SAFWAN APPS):**
  - `main` branch holds the Android project (`app/src/main/assets/`).
  - `gh-pages` branch root (`/`) hosts the live GitHub Pages PWA (`index.html`, `sw.js`, `manifest.webmanifest`, `pages/`).
  - On the PWA, pages are cached on-demand by the Service Worker in a persistent page cache (`hafezi-quran-pages-v1`, separate from `APP_CACHE`) so offline-cached pages survive app-shell updates.
- **Locked-In Reader UX:**
  - Mobile: GPU-composited horizontal RTL swipe (`translate3d`).
  - Desktop: Continuous vertical PDF-style scroll with `Ctrl +/-/0`, `Ctrl+wheel`, and drag-to-pan.
  - Compact keyboard-aware Para (1–30) & Page jump dialog focusing Para first and staying centered above the mobile IME.
  - Last-read page persisted in `localStorage`.
- **PWA Install Pill Invariant:** Shown **only on mobile** (Android Chrome 1-tap `beforeinstallprompt` / iOS Safari *Share → Add to Home Screen*), never on desktop, never in standalone/installed mode, dismissible per session via `×`.

---

## 2. File Map

| Path / Branch | Role |
| :--- | :--- |
| `main`: `app/src/main/java/com/safwan/hifzquran/MainActivity.java` | Edge-to-Edge WebView host (`#0F6B4F` scrim), dynamic API 33+ predictive back, `onRenderProcessGone` recovery, zero-permission `AndroidBridge.setKeepScreenOn` |
| `main`: `app/src/main/assets/index.html` | Offline Mushaf reader UI & navigation logic bundled in APK |
| `main`: `app/src/main/assets/pages/*.webp` | 610 bundled 15-line Hafezi Quran pages (`002.webp`–`611.webp`) |
| `main`: `app/build.gradle` | SDK levels, `noCompress 'webp'`, versionCode/versionName, release signing |
| `gh-pages`: `/index.html`, `/sw.js`, `/manifest.json` | Live GitHub Pages PWA (must mirror UI updates from `main` and bump `APP_CACHE` in `sw.js`, keeping `PAGES_CACHE` persistent) |

---

## 3. Universal Release Signing (`SafwanApps`)

**NEVER generate a new keystore.** All Safwan Android apps share the single `SafwanApps` release keystore:

- **Alias:** `safwanapps`
- **Owner DN:** `CN=Md. Safwan, OU=Mobile, O=SafwanApps, L=Dhaka, ST=Dhaka, C=BD`
- **SHA-256 (Colon):** `48:D4:5C:C0:30:BC:54:83:F2:E1:08:C6:C1:C6:42:8D:2B:CE:56:AF:E3:63:4A:86:3D:6C:C1:92:3E:7F:64:E2`
- **SHA-256 (Hex):** `48d45cc030bc5483f2e108c6c1c6428d2bce56afe3634a863d6cc1923e7f64e2`
- **Local Path:** `..\release.keystore` (referenced by git-ignored `keystore.properties`).
- **Recovery:** If missing on a new machine, download from Google Drive (`sayedmdsafwan@gmail.com`) folder `SafwanApps-Keystore-Backup` (`release.keystore` + `KEYSTORE_BACKUP_INFO.txt`) and verify SHA-256 before building.
- **Security:** NEVER commit `release.keystore`, `*.jks`, `keystore.properties`, or `local.properties`.

---

## 4. Build, Verification & Release Checklist

> **JDK Note:** Use Android Studio's embedded JBR (JDK 17/21) as `JAVA_HOME` if system Java is JDK 25+.

```powershell
# 1. Clean release build
.\gradlew.bat clean assembleRelease --no-daemon

# 2. Verify APK signature (must match SafwanApps SHA-256 above)
apksigner verify --print-certs app/build/outputs/apk/release/app-release.apk

# 3. Verify GitHub Pages deployment after pushing `gh-pages`
gh api repos/sayedmdsafwan/HifzQuran/pages --jq "{status, html_url}"
```

**Release & Hub Sync Rules:**
1. Bump `versionCode` (+1) and `versionName` incrementally in `app/build.gradle` only when shipping an APK release.
2. Upload signed APK to GitHub Releases as `HifzQuran-v<versionName>.apk` (and update `fallbackVersion` / `fallbackApkUrl` in `sayedmdsafwan.github.io/app.js` + `HifzQuran/README.md`).
3. If reader UI changed, mirror the update onto `gh-pages`, bump `APP_CACHE` in `gh-pages/sw.js` (leaving `PAGES_CACHE` intact), push `gh-pages`, and visually verify the live PWA & Safwan Apps Hub.
