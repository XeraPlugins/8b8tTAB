package me.gb8.tablist;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import net.kyori.adventure.text.Component;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.List;

/** Shows the header and footer from config.yml in the player list. Works on Paper and Folia. */
public final class TabListPlugin extends JavaPlugin implements Listener {
    private volatile String header = "";
    private volatile String footer = "";
    private volatile Languages languages;
    private ScheduledTask task;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        load();
        getServer().getPluginManager().registerEvents(this, this);
    }

    @Override
    public void onDisable() {
        for (Player player : getServer().getOnlinePlayers()) {
            player.sendPlayerListHeaderAndFooter(Component.empty(), Component.empty());
        }
    }

    /** Reads the config and restarts the refresh, which also sends the new text to everyone. */
    private void load() {
        File file = new File(getDataFolder(), "languages.yml");
        if (!file.exists()) saveResource("languages.yml", false);
        languages = new Languages(YamlConfiguration.loadConfiguration(file));
        boolean on = getConfig().getBoolean("header-footer.enabled", true);
        header = on ? String.join("\n", getConfig().getStringList("header-footer.header")) : "";
        footer = on ? String.join("\n", getConfig().getStringList("header-footer.footer")) : "";
        long ticks = Math.max(1, getConfig().getLong("refresh-interval", 1000) / 50);
        if (task != null) task.cancel();
        task = getServer().getGlobalRegionScheduler().runAtFixedRate(this, t -> {
            for (Player player : getServer().getOnlinePlayers()) send(player);
        }, 1L, ticks);
    }

    private void send(Player player) {
        int online = getServer().getOnlinePlayers().size();
        int max = getServer().getMaxPlayers();
        Languages text = languages;
        String language = text.pick(player.locale());
        player.sendPlayerListHeaderAndFooter(
            TabText.render(text.fill(header, language), player.getName(), player.getPing(), online, max),
            TabText.render(text.fill(footer, language), player.getName(), player.getPing(), online, max));
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onJoin(PlayerJoinEvent event) {
        send(event.getPlayer());
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length != 1 || !args[0].equalsIgnoreCase("reload")) return false;
        reloadConfig();
        load();
        sender.sendMessage(TabText.colour("&aTab list reloaded."));
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        return args.length == 1 ? List.of("reload") : List.of();
    }
}
