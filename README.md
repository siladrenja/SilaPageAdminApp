# SilaPage Admin App

Native Android admin client for [SilaPage](../SilaPage), built with Kotlin and Jetpack Compose.

## Development

This repository includes a Nix development shell with JDK 17, Gradle, Android SDK platform 35,
build tools, and platform tools:

```bash
nix develop
gradle assembleDebug
```

The generated debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Current scope

The first slice contains the login and overview experiences. The overview keeps the same content
areas as the existing web admin (`Images`, `Posts`, `Skills`, `Experience`, `Galleries`, and
`Contacts`) while leaving each area ready to become its own mobile destination.

The login flow currently uses a local preview repository so the UI can be exercised without
changing the existing gRPC-Web server. The repository boundary is intentionally isolated so the
SilaPage authentication and admin data transport can be connected next without changing the
screens.

