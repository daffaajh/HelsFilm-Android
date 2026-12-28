# HelsFilm Android (v1.01.00)

Dedicated Android mobile client (`com.helsfilm.app`) for HelsFilm, built with Compose Multiplatform and Media3 ExoPlayer.

## Features

- **Obsidian Cinema UI**: Dark-first mobile experience with search, detail pages, watch history sync, and watchlist.
- **Media3 ExoPlayer**: Adaptive HLS & progressive MP4 streaming, unified **Kualitas Video** selector (only real available qualities + Auto), Picture-in-Picture, and 100ms-precision subtitle rendering with quick sync controls (`-0.5s`, `-0.1s`, `+0.1s`, `+0.5s`, `Reset`).
- **Offline Downloads**: Background foreground-service MP4 downloads with path traversal protection and local subtitle playback.
- **TV QR Pairing & Handoff**: Scan `helsfilm://pair` QR codes on HelsFilm TV to sign in and transfer playback sessions between phone and TV.
- **In-App Auto-Update**: Automatic update check against `https://helsfilm-api.backend.nyc.boxd.sh/v1/updates/latest?platform=android` with HTTPS-only download, SHA-256 verification, and FileProvider APK installation.
- **Security Hardened**: TLS-only (`usesCleartextTraffic="false"`), system CA trust anchors only, encrypted token storage, and `allowBackup="false"`.

## Release CI

GitHub Actions (`.github/workflows/android-build.yml`) runs unit tests, builds the R8-minified release APK (`HelsFilm-Android-v1.01.00.apk`), computes its SHA-256 checksum, and publishes GitHub Release `v1.01.00`.
