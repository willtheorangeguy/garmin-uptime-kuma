# Development

Install the [source build prerequisites](installation.md). Run the simulator for the selected profile before testing on hardware.

```powershell
$env:CIQ_DEVICE = "fr170"
python scripts/ciq.py test --key C:\keys\developer.der
python scripts/ciq.py sim --key C:\keys\developer.der
```

Verify scrolling, opening All monitors, returning to the list and refreshing. Check the disconnected view after a successful sync.

## Releases

Match the release tag to the manifest version. Publishing a GitHub release starts the Connect IQ build. The workflow compiles the manifest profiles and groups identical signed programs. Check the compatibility table, setup archive and checksums on the [release page](https://github.com/willtheorangeguy/garmin-uptime-kuma/releases/latest). Keep a persistent private key for Store submissions.
