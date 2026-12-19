# Configuration

## Gateway source

From the WristLab Gateway v2 directory, run `Configure.cmd add` on Windows or `sh configure.sh add` on Linux. Choose `uptime-kuma`, enter a short source name and supply the Prometheus HTTPS origin. Use `{}` for source options. Check that `monitor_status` returns samples in Prometheus. The gateway uses the first source for this app.

Restart the gateway after source changes. Run `Configure.cmd token` or `sh configure.sh token` for `uptime-kuma`. Keep the revocation ID. Each app needs its own token.

## Watch settings

The sideload script writes a SET file. For a Connect IQ Store installation, use the app settings in Connect IQ. Both methods update the same watch properties.

| Setting | Default | Example or effect |
| --- | --- | --- |
| Gateway HTTPS URL | Empty | `https://lab.example.org` without a trailing slash or API path |
| Access token | Empty | Paste the gateway token for `uptime-kuma`. Keep upstream secrets on the server. |
| Instance name | Empty | Reserved. The v2 client does not send this field. |
| Refresh minutes | 15 | Off, 5, 15, 30 or 60. Manual refresh still works when off. |
