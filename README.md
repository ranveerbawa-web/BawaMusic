<div align="center">

<img src="app/src/main/res/drawable-nodpi/bawa_music_brand.png" alt="BAWA MUSIC logo" width="220" />

# BAWA MUSIC

**Your music. Your vibe.**

Developed by **Ranveer Bawa**.

An independently branded Android fork of [LastWave Native](https://github.com/Clash-Projects/LastWave-native). This project retains the upstream architecture and GPL-3.0 licensing; it is not an official release by the original LastWave developers.

</div>

---

## Features

<table>
  <tr>
    <td width="50%" valign="top">

#### Playback
- Stream any track or video from YouTube Music
- Background playback with lockscreen & Android Auto controls
- High-res audio downloads with embedded tags & `.lrc` lyrics
- Download & cache for offline listening
- Skip silence & sleep timer

</td>
    <td width="50%" valign="top">

#### Audio
- Bit-Perfect USB DAC output (direct hardware bypass)
- Lossless FLAC addon support (up to 24-bit Hi-Res)
- 15-band Parametric Equalizer & AutoEQ headphone presets
- Smart Automix transitions & smooth crossfade
- Audio normalization (ReplayGain / LUFS)
- Real-time tempo & pitch control

</td>
  </tr>
  <tr>
    <td width="50%" valign="top">

#### Lyrics & Discovery
- Live millisecond-synchronized lyrics (LRCLIB)
- Lyrics romanization for non-Latin scripts (Japanese, Korean, etc.)
- Multi-language lyrics translation
- Spotify Canvas & animated video backgrounds (Apple Music)
- Personalized quick picks, mood radios & genre discovery
- Search songs, albums, artists, videos, and playlists

</td>
    <td width="50%" valign="top">

#### Library & Account
- Full library management & offline cached library
- Spotify Integration (Account login, Liked Songs sync & deep links)
- Import public playlists from Spotify & Apple Music
- YouTube Music account login & bidirectional sync
- Local & cloud playlists with custom reordering
- Custom audio tag editing & cover art selection

</td>
  </tr>
  <tr>
    <td width="50%" valign="top">

#### Social
- Listen together with friends in real-time
- Built-in Last.fm scrobbler with background tracking
- Safe Discord Rich Presence with live album art
- Export and share lyrics as aesthetic quote cards

</td>
    <td width="50%" valign="top">

#### Interface
- Material 3 Expressive & Liquid Glass UI
- Real-time backdrop refraction shaders
- Dynamic Monet theming + 19 preset color palettes
- Light, Dark, Pure Black (AMOLED), and Dynamic modes
- Interactive home screen widgets & fluid tactile haptics

</td>
  </tr>
</table>

---



## Getting Started

### Installation

| Channel | Source | Compatibility |
|:---|:---|:---|
| **Stable Release** | [GitHub Releases](https://github.com/Clash-Projects/LastWave-native/releases) | Recommended for all users • Android 7.0+ (API 24+) |
| **Nightly Builds** | [GitHub Actions](https://github.com/Clash-Projects/LastWave-native/actions) | Latest automated builds with bleeding-edge features |
| **Desktop App** | [LastWave-Desktop](https://github.com/Clash-Projects/LastWave-Desktop) | Official desktop client for Windows, macOS & Linux |

### Quick Setup

1. Install the APK on your Android device.
2. *(Optional)* Navigate to **Settings → Audio** to configure:
   - **Bit-Perfect Output:** Enable exclusive USB DAC mode for bit-perfect audio.
   - **AutoEQ Presets:** Search for your headphones/IEMs to apply calibrated parametric EQ curves.
   - **Lossless Addons:** Enable the modular addon service for 24-bit Hi-Res FLAC playback.
3. Start streaming music, listening to customized radios, and enjoying synced lyrics!

---

## Building from Source

### Prerequisites
- **JDK:** OpenJDK 17 or higher
- **Android SDK:** API Level 37 (`compileSdk = 37`) with CMake & Android NDK installed (for native audio C++ engine & USB driver)

### Build Instructions

```bash
# Clone the repository
git clone https://github.com/Clash-Projects/LastWave-native.git
cd LastWave-native

# Build the release APK (requires a signing key, see below)
./gradlew assembleRelease

# The generated APK will be at:
# app/build/outputs/apk/release/app-release.apk
```

> [!TIP]
> For local development and debugging, run `./gradlew assembleDebug` or install directly to a connected device via `./gradlew installDebug`. Debug builds need no signing key.

### Release signing

Release variants are always signed, and the build refuses to fall back to the debug key. `./gradlew assembleRelease` therefore fails until you provide a keystore through one of these, set as an environment variable, a Gradle property (`-PNAME=value`), an entry in `local.properties`, or a `.env` file at the repo root:

- `SIGNING_KEY`: the keystore, base64-encoded, or
- `RELEASE_STORE_FILE`, `RELEASE_STORE_PASSWORD`, `RELEASE_KEY_ALIAS` and, if it differs from the store password, `RELEASE_KEY_PASSWORD`

Published APKs are built with `-PminSdk=24`, so they run on Android 7.0+. A plain local build defaults to `minSdk = 29`.

---

## Acknowledgements

BAWA MUSIC builds on LastWave Native and these open-source projects:

- **[Metrolist](https://github.com/MetrolistGroup/Metrolist)** — InnerTubeX & stream resolving
- **[SimpMusic](https://github.com/maxrave-dev/SimpMusic)** — Canvas extraction & Liquid Glass inspiration
- **[InnerTune](https://github.com/z-huang/InnerTune)** — InnerTube extraction architecture
- **[Decent USB Audio Driver](https://github.com/silva96/decent-usb-audio-driver)** — Bit-perfect direct USB DAC audio engine
- **[AutoEQ](https://github.com/jaakkopasanen/AutoEq)** — Headphone & IEM frequency-response calibration targets
- **[NewPipe](https://github.com/TeamNewPipe/NewPipeExtractor)** — Stream extraction & media URL resolving
- **[SponsorBlock](https://sponsor.ajay.app/)** — Video segment detection for music video intro skit synchronization
- **[LRCLIB](https://lrclib.net/)** — Real-time millisecond-synchronized lyrics database

[Here are many more who helped us a lot, thankuuuuuuuuu >3333](docs/credits.md)

---

## Contributors

The upstream LastWave Native project was made possible by its contributors. BAWA MUSIC retains the original attribution.

<p align="center">
  <a href="https://github.com/Clash-Projects/LastWave-Native/graphs/contributors">
    <img src="https://contrib.rocks/image?repo=Clash-Projects/LastWave-Native" alt="Contributors" />
  </a>
</p>

---

<h2 align="center">Translations</h2>

<p align="center">
  <a href="https://crowdin.com/project/lastwave-native">
    <img src="https://lastwave-crowdin-badges.clashgram.workers.dev/badge.svg" alt="Translated" />
  </a>
</p>

<p align="center">
  We use <a href="https://crowdin.com/project/lastwave-native">Crowdin</a> to translate LastWave. <a href="https://crowdin.com/project/lastwave-native">Contribute a translation</a>.
</p>

<p align="center">
  <a href="https://crowdin.com/project/lastwave-native">
    <img src="https://lastwave-crowdin-badges.clashgram.workers.dev/chart.svg" alt="Translation Progress" />
  </a>
</p>

---


## Disclaimer

BAWA MUSIC is an independently maintained fork of the open-source LastWave Native project.

- **No Affiliation:** This project is not affiliated with, funded, authorized, endorsed by, or in any way associated with Google LLC, YouTube, YouTube Music, Spotify, Apple Inc., Last.fm, or any of their subsidiaries.
- **Content Delivery:** BAWA MUSIC does not host, store on private servers, or distribute copyrighted media. All playback streams and metadata are resolved directly from public endpoints.
- **Trademarks:** All product names, logos, trademarks, and registered trademarks belong to their respective owners.

<!-- [![GitGem](https://gitgem.org/api/badge/github/Clash-Projects/LastWave-Native.svg)](https://gitgem.org/github/Clash-Projects/LastWave-Native) -->
<a href="https://gitgem.org/github/Clash-Projects/LastWave-Native"><img src="https://gitgem.org/api/badge/github/Clash-Projects/LastWave-Native.svg" width="0" height="0" alt="" /></a>
