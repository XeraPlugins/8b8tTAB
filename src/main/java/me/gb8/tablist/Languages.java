package me.gb8.tablist;

import org.bukkit.configuration.ConfigurationSection;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/** The translated lines from languages.yml. Picks languages the same way as 8b8tCore. */
final class Languages {
    private static final Map<String, String> OLD_CODES = Map.of("in", "id", "iw", "he", "tl", "fil");

    private final Map<String, Map<String, String>> lines = new HashMap<>();

    Languages(ConfigurationSection file) {
        for (String language : file.getKeys(false)) {
            ConfigurationSection section = file.getConfigurationSection(language);
            if (section == null) continue;
            Map<String, String> text = new HashMap<>();
            for (String key : section.getKeys(false)) text.put(key, section.getString(key, ""));
            lines.put(language, text);
        }
    }

    /** The player's language if there is a translation, otherwise English. */
    String pick(Locale locale) {
        String language = locale.getLanguage();
        language = OLD_CODES.getOrDefault(language, language);
        if (language.equals("zh")) {
            String country = locale.getCountry();
            if (locale.getScript().equals("Hant") || country.equals("TW") || country.equals("HK") || country.equals("MO")) {
                language = "zh_tw";
            }
        }
        return lines.containsKey(language) ? language : "en";
    }

    /** Fills in %login% and the other translated lines. A line missing from a language is shown in English. */
    String fill(String text, String language) {
        Map<String, String> all = new HashMap<>(lines.getOrDefault("en", Map.of()));
        all.putAll(lines.getOrDefault(language, Map.of()));
        for (var line : all.entrySet()) text = text.replace("%" + line.getKey() + "%", line.getValue());
        return text;
    }
}
