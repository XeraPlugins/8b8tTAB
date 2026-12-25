package me.gb8.tablist;

import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Test;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TabTextTest {
    @Test
    void coloursAndPlaceholders() {
        var shown = TabText.render("&98b&78t &#ff8800%player%\n&6&l%online%&r/%maxplayers% %ping%ms", "Steve", 42, 7, 100);
        assertEquals("8b8t Steve\n7/100 42ms", PlainTextComponentSerializer.plainText().serialize(shown));
        assertEquals("§98b§78t", LegacyComponentSerializer.legacySection().serialize(TabText.colour("&98b&78t")));
    }

    @Test
    void everyLanguageFillsTheDefaultLayout() throws Exception {
        var config = resource("/config.yml");
        var file = resource("/languages.yml");
        var languages = new Languages(file);
        assertEquals(31, file.getKeys(false).size());
        for (String language : file.getKeys(false)) {
            assertEquals(file.getConfigurationSection("en").getKeys(false),
                file.getConfigurationSection(language).getKeys(false), language);
            String layout = String.join("\n", config.getStringList("header-footer.header"))
                + "\n" + String.join("\n", config.getStringList("header-footer.footer"));
            var text = PlainTextComponentSerializer.plainText().serialize(
                TabText.render(languages.fill(layout, language), "Steve", 1, 2, 3));
            assertFalse(text.contains("&") || text.contains("%"), text);
            for (String part : new String[]{"[YES]", "[NO]", "/premium", "/cracked", "8b8t"}) {
                assertTrue(text.contains(part), language + " has no " + part);
            }
        }
    }

    @Test
    void picksThePlayersLanguage() throws Exception {
        var languages = new Languages(resource("/languages.yml"));
        assertEquals("fr", languages.pick(Locale.CANADA_FRENCH));
        assertEquals("pt", languages.pick(Locale.of("pt", "BR")));
        assertEquals("zh", languages.pick(Locale.of("zh", "CN")));
        assertEquals("zh_tw", languages.pick(Locale.of("zh", "TW")));
        assertEquals("zh_tw", languages.pick(Locale.of("zh", "HK")));
        assertEquals("he", languages.pick(Locale.of("iw", "IL")));
        assertEquals("fil", languages.pick(Locale.of("tl", "PH")));
        assertEquals("en", languages.pick(Locale.of("sv", "SE")));
    }

    private static YamlConfiguration resource(String name) throws Exception {
        try (var in = new InputStreamReader(TabTextTest.class.getResourceAsStream(name), StandardCharsets.UTF_8)) {
            return YamlConfiguration.loadConfiguration(in);
        }
    }
}
