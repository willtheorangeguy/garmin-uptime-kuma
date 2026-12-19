# WristLab Kuma
![Logo](logo.png)

Connect IQ preview for Forerunner 170 and 170 Music. Requires WristLab Gateway v2 with a token scoped to `uptime-kuma`.

Run `python scripts/ciq.py sideload --key path/to/key.der` with Connect IQ SDK 9.2 and Java installed. Copy build/WLKuma.prg to GARMIN/APPS and disconnect. Copy build/WLKuma-settings.json beside the launcher in scripts/sideload-settings. Run Configure WLKuma.cmd, then transfer WLKuma.SET to GARMIN/APPS/SETTINGS. Delete the local SET after transfer. Store builds use Connect IQ settings with the same gateway URL and token.

Swipe up or down to scroll, tap a row to open it, swipe right to go back and tap the list footer to refresh. UP/DOWN, START, BACK and hold UP for refresh, favourites, charts and diagnostics. A timestamp indicates cached readings. Background updates are best effort.

![v0.2 simulator preview](preview.png)
