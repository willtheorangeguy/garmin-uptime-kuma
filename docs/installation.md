# Installation

## Requirements

The configuration script uses Windows, Java and the Garmin Connect IQ SDK. Activate the SDK in SDK Manager or set `CONNECTIQ_SDK` to its installation directory. Check that `java -version` works in the same terminal.

=== "Release ZIP"

    Follow the [two USB transfers](getting-started.md). Keep the launcher, Java source and settings JSON together. The sample SET contains dummy credentials.

=== "Source build"

    Install Python 3, SDK 9.2 and your device profile. From the project root run these PowerShell commands with your developer key.

    ```powershell
    $env:CIQ_DEVICE = "fr170"
    python scripts/ciq.py sideload --key C:\keys\developer.der
    ```

    Copy `build/WLKuma.prg` to the watch. Place `build/WLKuma-settings.json` beside the launcher in `scripts/sideload-settings` and complete the settings transfer.

## Upgrading

Check the new compatibility table each time. Replace the program under the same short filename, disconnect and verify a fresh reading. Regenerate settings if the app requests them.

## Uninstalling

Revoke the token on the gateway. Remove the app and its settings from the watch and delete any remaining generated SET files.
