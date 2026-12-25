package me.gb8.tablist;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

/** Turns config text into what the client shows. */
final class TabText {
    /** & codes (&6, &l, &r) and hex (&#ff8800). */
    private static final LegacyComponentSerializer COLOURS =
        LegacyComponentSerializer.builder().character('&').hexColors().build();

    private TabText() {
    }

    static Component colour(String text) {
        return COLOURS.deserialize(text);
    }

    static Component render(String text, String player, int ping, int online, int max) {
        return colour(text
            .replace("%online%", Integer.toString(online))
            .replace("%maxplayers%", Integer.toString(max))
            .replace("%ping%", Integer.toString(ping))
            .replace("%player%", player));
    }
}
