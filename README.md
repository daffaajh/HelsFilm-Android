# HelsFilm Android (v1.04.01)

Dedicated Android mobile client (`com.helsfilm.app`) for HelsFilm, built with Compose Multiplatform and Media3 ExoPlayer.

## Features

- **Obsidian Cinema UI**: Dark-first mobile experience with search, detail pages, watch history sync, watchlist with **EP BARU** badges, and **Putar di TV** one-tap handoff.
- **Media3 ExoPlayer**: Parallel multi-source resolution discovery (Mobile BFF, TV BFF, Web & Mirrors), adaptive HLS & progressive MP4 streaming, unified **Kualitas Video** selector, Picture-in-Picture, **Audio Background Mode (Plus)**, **Watch Party (Nonton Bareng)** realtime sync, and 100ms-precision subtitle rendering.
- **Offline Downloads & Smart Downloads**: Single-episode downloads remain free for all plans; **Unduh 1 Season** batch download and **Smart Downloads (Wi-Fi)** for HelsFilm Plus.
- **Mini Remote TV & Active Playback Status**: Control paired online TVs (Play/Pause, -10s, +10s, Prev/Next Ep) directly from Profile and view what each device is currently playing.
- **HelsFilm Plus & Voucher Redeem**: View account plan status (`HELSFILM PLUS` / `FREE`) and activate voucher codes (`HELS-XXXX-XXXX`).
- **In-App Auto-Update**: Automatic update check against `https://helsfilm-api.backend.nyc.boxd.sh/v1/updates/latest?platform=android` with HTTPS-only download, SHA-256 verification, and FileProvider APK installation.
- **Security Hardened**: TLS-only (`usesCleartextTraffic="false"`), system CA trust anchors only, encrypted token storage, and `allowBackup="false"`.

## Release CI

GitHub Actions (`.github/workflows/android-build.yml`) runs unit tests, builds the R8-minified release APK (`HelsFilm-Android-v1.04.01.apk`), computes its SHA-256 checksum, and publishes GitHub Release `v1.04.01`.
