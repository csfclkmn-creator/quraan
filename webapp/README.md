# Tilawa webapp

A small Android app that opens the real Tilawa app, [tilawa.dev](https://tilawa.dev), full screen in a WebView.

The recitation engine, the surah picker and the word-by-word tracking are the site's own code. This
module only supplies what a browser tab normally gives the page:

- the microphone, through `WebChromeClient.onPermissionRequest` plus the `RECORD_AUDIO` runtime permission
- media playback without a tap, so the page can play its own recordings
- storage that survives between launches: DOM storage and the Cache API, where the one-time model
  download lives, are never cleared
- offline starts from that cache when the device has no connection
- back goes through the page history first

Nothing in `packages/` is used or changed; this is a separate Gradle build.

```sh
./gradlew :app:assembleDebug
```

The debug APK lands in `app/build/outputs/apk/debug/`, is debug-signed, and installs directly.
GitHub Actions builds it on every push to `main` (`.github/workflows/android-apk.yml`, job `webapp`).
