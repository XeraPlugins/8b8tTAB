# 8b8tTAB

The tab list header and footer for 8b8t's auth server. Replaces the TAB plugin there.

Runs on Paper and Folia, 1.21.10 up to 26.3 (Java 21 or newer).

1. Remove the TAB jar from `plugins`: both would set the header and footer.
2. Put `8b8tTAB.jar` in `plugins` and restart.
3. Edit `config.yml` or `languages.yml` in `plugins/8b8tTAB`, then run `/tablist reload`.

`/tablist reload` needs op or the `8b8ttab.reload` permission. It also works from the console.

`config.yml` is the layout: the `header-footer` part of TAB's, without the rest. `languages.yml` has the text in the same 31 languages as 8b8tCore. Players see their own Minecraft language, or English if there is no translation.

Players only see their own name in the list. Set `only-show-self: false` to show everyone.

Colours use `&` codes (`&6`, `&l`) or hex (`&#ff8800`). Placeholders: `%online%`, `%maxplayers%`, `%player%`, `%ping%`.
