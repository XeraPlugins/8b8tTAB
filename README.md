# 8b8tTAB

The tab list header and footer for 8b8t's auth server. Replaces the TAB plugin there.

Runs on Paper and Folia, 1.21.10 up to 26.3 (Java 21 or newer).

1. Remove the TAB jar from `plugins`: both would set the header and footer.
2. Put `8b8tTAB.jar` in `plugins` and restart.
3. Edit `plugins/8b8tTAB/config.yml`, then run `/tablist reload`.

`/tablist reload` needs op or the `8b8ttab.reload` permission. It also works from the console.

The config is the `header-footer` part of TAB's, without the rest.

Colours use `&` codes (`&6`, `&l`) or hex (`&#ff8800`). Placeholders: `%online%`, `%maxplayers%`, `%player%`, `%ping%`.
