<div align="center">
  <h1><img src=".github/assets/litube-icon.svg" alt="Litube icon" width="80" height="68"><br>Litube</h1>
<p>An unofficial, open-source YouTube client for Android.</p>

  <p>
    <!-- Restore the F-Droid badge when its package is updated to v4.
    <a href="https://f-droid.org/packages/com.hhst.litube/"><img src="https://f-droid.org/badge/get-it-on.png" alt="Get it on F-Droid" height="80"></a>
    -->
    <a href="https://github.com/HydeYYHH/Litube/releases"><img src=".github/assets/download-github.svg" alt="Get it on GitHub" width="206" height="80"></a>
  </p>

  <p>
    <img src="https://img.shields.io/badge/version-v4.0.0-C71C3A?style=flat-square" alt="Litube v4.0.0">
    <img src="https://img.shields.io/badge/Android-7.0%2B-3DDC84?style=flat-square" alt="Android 7.0 or later">
    <a href="LICENSE"><img src="https://img.shields.io/badge/License-GPL--3.0-596273?style=flat-square" alt="GPL v3 license"></a>
  </p>
</div>

## Echo Show 5 向けの Litube ES5

`echo-show-5` ブランチでは、Litube v4.0.0 を第2世代 Echo Show 5（`cronos`、32ビット ARM）向けに調整しています。[ES5 版の APK はこのフォークの Releases](https://github.com/YotsuhaMeru/Litube/releases/latest) から入手できます。上のダウンロードボタンは開発元の配布ページを開きます。

- ホームの画像キャッシュを10 MiBに抑え、低メモリ端末では動画とショートの先読みを省きます。
- Echo の横画面では、通常再生中に動画の横で概要やコメントを読めます。タイトルをタップすると概要が開き、もう一度タップすると閉じます。全画面で見ているときは通常表示に戻すと詳細欄が現れます。
- ログイン中に動画の概要が届かない場合、概要を開いたときに限り、同じ動画の公開ページから本文を補います。再生中のアカウントやおすすめはそのままです。
- 動画の下に十分な高さがない場合、歯車のメニューを動画に重ねて表示します。上下にスクロールして画質、再生速度、音声などを選べます。
- 端末が日本語なら日本語、英語なら英語のタイトルを優先します。翻訳がない動画では YouTube が返す原題を表示します。外部翻訳サービスへの送信や、タイトル翻訳専用の追加リクエストはありません。

アプリの画面表示に別の言語を指定しても、動画タイトルは端末の言語に従います。起動時と [Android の設定変更時](https://developer.android.com/reference/android/app/Application#onConfigurationChanged(android.content.res.Configuration)) に言語を読み取ります。地域やログイン状態を維持し、ホームと再生ページのキャッシュを言語別に管理します。

日本語と英語以外では、一部の公開カテゴリ一覧と検索フィルターの取得に英語を使います。検索結果、おすすめ、再生ページには端末の言語を指定します。

アプリ名は `Litube ES5`、パッケージは `com.hhst.litube.cronos` です。公式版と併用できます。既存の ES5 版を上書きする場合は同じ鍵で署名してください。元のタイトルを指定する設定や DeArrow のタイトル置換を有効にすると、表示が変わることがあります。

JDK 21 と Android SDK 36 を用意し、Windows では `.\gradlew.bat :app:testDebugUnitTest :app:lintDebug :app:assembleRelease` を実行します。署名前の APK は `app/build/outputs/apk/release/` に出力されます。署名鍵は各自で管理してください。

## Litube

Built on a [fork of MediaServiceCore](https://github.com/HydeYYHH/MediaServiceCore), the YouTube engine used by [SmartTube](https://github.com/yuliskov/SmartTube), and inspired by [NewTube](https://github.com/aleixrodriala/newtube). Our thanks to the maintainers and contributors of both projects for the work, code, and ideas that make Litube possible.

Browse videos and Shorts, follow your favorite channels, and organize your playlists in an Android interface built with Jetpack Compose. Watch videos, listen in the background, or save your favorites for offline playback.

## Previews

<p align="center">
  <a href=".github/assets/screenshots/v4-home.png"><img src=".github/assets/screenshots/v4-home.png" alt="Home" title="Home" height="420"></a>
  &nbsp;
  <a href=".github/assets/screenshots/v4-search.png"><img src=".github/assets/screenshots/v4-search.png" alt="Search" title="Search" height="420"></a>
  &nbsp;
  <a href=".github/assets/screenshots/v4-playback.png"><img src=".github/assets/screenshots/v4-playback.png" alt="Playback" title="Playback" height="420"></a>
  &nbsp;
  <a href=".github/assets/screenshots/v4-subscriptions.png"><img src=".github/assets/screenshots/v4-subscriptions.png" alt="Subscriptions" title="Subscriptions" height="420"></a>
</p>

## Features

- **Browse YouTube.** Explore your home feed, search for videos, and browse channels, playlists, Shorts, and your library.
- **Play your way.** Enjoy ad-free playback with controls for video quality, speed, subtitles, and audio tracks. Keep listening in the background, use picture-in-picture or the mini-player, or cast to another device.
- **Download for later.** Save videos, audio, subtitles, or entire playlists. Choose the quality and language, and pause or resume downloads as needed.
- **Keep things organized.** Build queues with shuffle, repeat, and autoplay. Watch history and Watch later are available even when you're signed out.
- **Multiple accounts, all in one.** Easily switch between your anonymous account and multiple signed-in accounts.
- **Make it yours.** Customize SponsorBlock, playback gestures, themes, and language. Enable DeArrow for alternative titles and thumbnails.

## Downloads

Get APKs and release notes from [GitHub Releases](https://github.com/HydeYYHH/Litube/releases), or [build the app from source](#build-from-source).

**Requirements:** Android **7.0 / API 24** or later and an up-to-date **Android System WebView**. Picture-in-picture requires Android **8.0 / API 26** or later and a compatible device.

## Milestones

| Release | Milestone |
| --- | --- |
| [v1](https://github.com/HydeYYHH/Litube/releases/tag/v1.4.9)<br>`2025-02` | **The start of our journey**<br>A lightweight WebView client with ad blocking, background playback and downloads. |
| [v2](https://github.com/HydeYYHH/Litube/releases/tag/v2.0.0)<br>`2026-01` | **Playback and downloads**<br>Added native Media3 player, NewPipe-based stream extraction, picture-in-picture, and a download manager while keeping YouTube's web interface. |
| [v3](https://github.com/HydeYYHH/Litube/releases/tag/v3.0.0)<br>`2026-10` | **A Kotlin rewrite**<br>Rebuilt the app with Kotlin and Jetpack Compose, reworking player and downloader while keeping WebView-based browsing. |
| [v4.0.0](https://github.com/HydeYYHH/Litube/releases)<br>`2026-11` | **Native browsing**<br>Replaced WebView browsing with native Compose screens and [MediaServiceCore](https://github.com/HydeYYHH/MediaServiceCore), bringing anonymous and signed-in accounts together with the Media3 player and download system. |

## Build from source

Use **JDK 21**, **Android SDK Platform 36**, and **Build Tools 36.0.0** to match the CI environment. The repository includes a **Gradle 8.11.1** wrapper.

Clone the repository:

```sh
git clone https://github.com/HydeYYHH/Litube.git
cd Litube
```

Gradle downloads MediaServiceCore v1.0.0 from JitPack using the version pinned in `gradle/libs.versions.toml`.

Set `ANDROID_HOME` to your Android SDK directory, or set `sdk.dir` in an untracked `local.properties` file. Then build the debug APK:

```sh
./gradlew :app:assembleDebug
```

On Windows, replace `./gradlew` with `.\gradlew.bat` in these commands.

The debug APK is saved to `app/build/outputs/apk/debug/app-debug.apk`. Debug builds use the application ID `com.hhst.litube.debug`; release builds use `com.hhst.litube`.

To build the release APK, run `./gradlew :app:assembleRelease`. The unsigned APK is saved to `app/build/outputs/apk/release/app-release-unsigned.apk`; sign it with your release key before distribution.

<details>
<summary><strong>Tests and verification</strong></summary>

Run unit tests and Android lint checks:

```sh
./gradlew :app:testDebugUnitTest :app:lintDebug
```

Build the instrumented test APK:

```sh
./gradlew :app:assembleDebugAndroidTest
```

Instrumented tests use local fixtures by default. To run live-service read checks, pass `network=1` as an instrumentation runner argument. See [CONTRIBUTING.md](CONTRIBUTING.md) and the [Android workflow](.github/workflows/android.yml) for device testing and release verification, including R8 checks.

</details>

<details>
<summary><strong>Tech stack</strong></summary>

Litube is built with **Kotlin**, Jetpack Compose / Material 3, **AndroidX Media3**, **coroutines / StateFlow**, **Koin**, **Room**, **WorkManager**, and **OkHttp**.

Content and stream extraction are provided by the [MediaServiceCore fork maintained for Litube](https://github.com/HydeYYHH/MediaServiceCore).

</details>

## Contributing

Bug reports, translations, and focused pull requests are welcome. Read [CONTRIBUTING.md](CONTRIBUTING.md) for the project structure, coding conventions, and validation steps.

When [reporting a bug](https://github.com/HydeYYHH/Litube/issues), include your app version, device model, Android version, steps to reproduce the issue, and what you expected to happen. Describe what happened instead and attach a diagnostic archive if available.

## Acknowledgements

Built on a [fork of MediaServiceCore](https://github.com/HydeYYHH/MediaServiceCore), the YouTube engine used by [SmartTube](https://github.com/yuliskov/SmartTube), and inspired by [NewTube](https://github.com/aleixrodriala/newtube). Our thanks to the maintainers and contributors of both projects for the work, code, and ideas that make Litube possible.

Parts of the Cast implementation are adapted from [NewTube](https://github.com/aleixrodriala/newtube), with the original license and attribution retained. Litube also builds on AndroidX Media3 and the wider open-source Android ecosystem, with support for SponsorBlock and DeArrow.

## Star History

<p align="center">
  <a href="https://www.star-history.com/?repos=HydeYYHH%2FLitube&type=date">
    <picture>
      <source media="(prefers-color-scheme: dark)" srcset="https://api.star-history.com/svg?repos=HydeYYHH/Litube&type=Date&theme=dark">
      <source media="(prefers-color-scheme: light)" srcset="https://api.star-history.com/svg?repos=HydeYYHH/Litube&type=Date">
      <img src="https://api.star-history.com/svg?repos=HydeYYHH/Litube&type=Date" alt="Litube star history" width="800">
    </picture>
  </a>
</p>

---

<p align="center">
  <strong>Litube</strong> · Licensed under the <a href="LICENSE">GNU GPL v3.0</a>
</p>
