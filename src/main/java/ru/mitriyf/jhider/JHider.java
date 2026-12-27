package ru.mitriyf.jhider;

import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;
import ru.mitriyf.jhider.command.JHiderCommand;
import ru.mitriyf.jhider.compat.abstraction.JHiderScheduler;
import ru.mitriyf.jhider.compat.impl.bukkit.JHiderBukkitScheduler;
import ru.mitriyf.jhider.compat.impl.folia.JHiderFoliaScheduler;
import ru.mitriyf.jhider.utils.Utils;
import ru.mitriyf.jhider.values.Values;

import java.util.concurrent.ThreadLocalRandom;

@Getter
public final class JHider extends JavaPlugin {
    private final ThreadLocalRandom rnd = ThreadLocalRandom.current();
    private final String configsVersion = "1.3";
    private JHiderScheduler jHiderScheduler;
    private int version = 13;
    private Values values;
    private Utils utils;

    @Override
    public void onEnable() {
        getLogger().info("Support: https://vk.com/jdevs");
        setupScheduler();
        tryGetServerVersion();
        values = new Values(this);
        utils = new Utils(this);
        utils.setup();
        values.setup(true);
        getCommand("jhider").setExecutor(new JHiderCommand(this));
        getServer().getMessenger().registerOutgoingPluginChannel(this, "BungeeCord");
    }

    @Override
    public void onDisable() {
        getLogger().info("To get support for the plugin, write to the discussion from where you got it or write here: https://vk.com/jdevs");
    }

    private void setupScheduler() {
        try {
            Class.forName("io.papermc.paper.threadedregions.scheduler.EntityScheduler");
            jHiderScheduler = new JHiderFoliaScheduler(this);
        } catch (Exception e) {
            jHiderScheduler = new JHiderBukkitScheduler(this);
        }
    }

    private void tryGetServerVersion() {
        try {
            String[] serverVersion = getServer().getBukkitVersion().split("-")[0].split("\\.");
            String subVersion = serverVersion[1];
            if (Integer.parseInt(serverVersion[0]) > 1) {
                version = 26;
            } else if (subVersion.length() >= 2) {
                version = Integer.parseInt(subVersion.substring(0, 2));
            } else {
                version = Integer.parseInt(subVersion);
            }
        } catch (Exception e) {
            getLogger().info("Version check failed. Default set version 26. Error: " + e);
            version = 26;
        }
    }
}
