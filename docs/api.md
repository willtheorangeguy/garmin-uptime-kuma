# Gateway API

The watch reads the `uptime-kuma` dashboard through Gateway v2. To isolate a phone or watch problem, test the same request from a machine that can reach the gateway. Set `WRISTLAB_TOKEN` privately in your shell and replace the example origin.

```sh
curl -fsS -H "Authorization: Bearer $WRISTLAB_TOKEN" \
  "https://lab.example.org/v2/uptime-kuma/summary?offset=0"
```

## Reading the response

The JSON includes `time`, `title`, `total`, `offset` and up to ten entries in `rows`. If `total` exceeds ten, set `offset=10` to read the next page. To open a child list, set `group` to the row’s URL-encoded group identifier and reset the offset to zero.

## Errors

| Result | What to check |
| --- | --- |
| 401 | Confirm the token is current and belongs to `uptime-kuma`. |
| 502 | Check upstream connectivity, certificates and metric labels. |
| 503 | Check that the gateway has a [configured source](configuration.md) for `uptime-kuma`. |

Keep the response private. It can contain names and identifiers from your network.
