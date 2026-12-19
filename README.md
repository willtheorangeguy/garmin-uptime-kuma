# WristLab Kuma
![Logo](logo.png)

Connect IQ watch app for Forerunner 170 and 170 Music. Requires WristLab Gateway v2 with a token scoped to `uptime-kuma`.

Run `python scripts/ciq.py sideload --key path/to/key.der` with Connect IQ SDK 9.2 and Java installed. Copy build/WLKuma.prg to GARMIN/APPS and disconnect. Copy build/WLKuma-settings.json beside the launcher in scripts/sideload-settings. Run Configure WLKuma.cmd, then transfer WLKuma.SET to GARMIN/APPS/SETTINGS. Delete the local SET after transfer. Store builds use Connect IQ settings with the same gateway URL and token.

Swipe up or down to scroll, tap a row to open it, swipe right to go back and tap the list footer to refresh. UP/DOWN, START, BACK and hold UP for refresh, favourites, charts and diagnostics. A timestamp indicates cached readings. Background updates are best effort.

![v0.2 simulator preview](preview.png)

## Releases

Download the ZIP for your device from [Releases](https://github.com/willtheorangeguy/garmin-uptime-kuma/releases/latest). Keep the short PRG filename inside the ZIP. The sample SET uses dummy credentials. Install the program and settings on separate USB connections.

Publishing a GitHub release with a tag matching the manifest (for example v0.2.0) builds both Forerunner profiles, signs with a temporary development key and attaches the PRGs, sideload kits, example settings, IQ package and SHA-256 checksums. To recover a failed build, dispatch Build Connect IQ release with the same tag. Use a persistent private signing key locally for Store submissions.

Maintainers can refresh the two Actions secrets using `python scripts/profiles.py PATH_TO_CONNECTIQ willtheorangeguy/garmin-uptime-kuma` with GitHub CLI authenticated. Supply the directory containing Devices/fr170 and Devices/fr170m from the SDK Manager. The workflow downloads the pinned Linux SDK independently.
