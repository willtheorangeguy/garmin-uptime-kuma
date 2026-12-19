# Architecture

The watch sends an authenticated HTTPS request through Garmin Connect. The gateway builds the All monitors view from Prometheus and returns compact rows.

```mermaid
flowchart LR
    Watch --> Phone[Garmin Connect]
    Phone --> Gateway[WristLab Gateway]
    Gateway --> Prometheus
```

## Data flow

`source/core/App.mc` loads settings, fetches `/v2/uptime-kuma/summary` and stores readings for disconnected use. Opening a group requests its children. Chart requests use `/v2/uptime-kuma/history` with the selected row ID and time range. Background refresh depends on the watch schedule.

## Project layout

- `resources/settings` defines the Connect IQ fields and defaults.
- `scripts/sideload-settings` generates local settings.
- `scripts/ciq.py` builds and tests the app.
