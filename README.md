<h1>Morivia TV <img src="assets/brand/app_logo_mark.png" alt="" height="52" align="right" /><br clear="right" /></h1>

A personal media app for Android TV and Google TV streamers.
Bring your own sources: Morivia turns your addons into a library with artwork, profiles, subtitles and your place saved on every screen. Licensed GPLv3, like the project it is built on.

**Version 0.1** · Not released on GitHub yet

## Get Morivia TV

- Morivia TV is installed on the streamer over ADB for now. The first GitHub release will be 0.1, and later releases go up by 0.1 each time.
- New versions install over the old one and keep your data. The app downloads updates in the background, and you decide when to install them.
- Sign in with your Nuvio account or continue as a guest.

The app ID is `com.morivia.tv`, so Morivia TV can be installed next to Nuvio.

## What Morivia TV does

Morivia TV is a modified version of [NuvioTV](https://github.com/NuvioMedia/NuvioTV), built with Kotlin, Jetpack Compose, TV Material 3 and Media3, with its own look and features. It shares its account, sync and addons with [Morivia](https://github.com/OckePocke9/MoriviaMobile) for phones and tablets.

## Build from source

Requires Java 21 or newer and the Android SDK (Android Studio is easiest). Optional keys, such as a TMDB or Trakt key, go in `local.properties` in the repository root and never enter the repository.

```bash
./gradlew :app:assembleFullDebug
```

The APKs are written to `app/build/outputs/apk/full/debug/`. Builds are signed with the computer's Android debug key unless a release key is set up as `MORIVIA_RELEASE_*` in `local.properties`.

## License and credits

[GNU General Public License v3.0](./LICENSE). Morivia TV is based on NuvioTV by the Nuvio developers. The Nuvio name and logo in the sign-in belong to Nuvio's service.
