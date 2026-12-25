package me.gb8.tablist;

import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Test;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class TabTextTest {
    @Test
    void coloursAndPlaceholders() {
        var shown = TabText.render("&98b&78t &#ff8800%player%\n&6&l%online%&r/%maxplayers% %ping%ms", "Steve", 42, 7, 100);
        assertEquals("8b8t Steve\n7/100 42ms", PlainTextComponentSerializer.plainText().serialize(shown));
        assertEquals("§98b§78t", LegacyComponentSerializer.legacySection().serialize(TabText.colour("&98b&78t")));
    }

    @Test
    void theDefaultConfigLeavesNoCodesBehind() throws Exception {
        try (var in = new InputStreamReader(getClass().getResourceAsStream("/config.yml"), StandardCharsets.UTF_8)) {
            var config = YamlConfiguration.loadConfiguration(in);
            assertEquals(6, config.getStringList("header-footer.header").size());
            assertEquals(6, config.getStringList("header-footer.footer").size());
            for (String part : new String[]{"header", "footer"}) {
                var text = PlainTextComponentSerializer.plainText().serialize(
                    TabText.render(String.join("\n", config.getStringList("header-footer." + part)), "Steve", 1, 2, 3));
                assertFalse(text.contains("&") || text.contains("%"), text);
            }
        }
    }
}
