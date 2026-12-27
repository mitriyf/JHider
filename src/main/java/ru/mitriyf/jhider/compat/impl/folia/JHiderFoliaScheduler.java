package ru.mitriyf.jhider.compat.impl.folia;

import io.papermc.paper.threadedregions.scheduler.AsyncScheduler;
import io.papermc.paper.threadedregions.scheduler.GlobalRegionScheduler;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import ru.mitriyf.jhider.JHider;
import ru.mitriyf.jhider.compat.abstraction.JHiderScheduler;

import java.util.concurrent.TimeUnit;

public class JHiderFoliaScheduler implements JHiderScheduler {
    private final JHider plugin;
    private final AsyncScheduler asyncScheduler;
    private final GlobalRegionScheduler globalScheduler;

    public JHiderFoliaScheduler(JHider plugin) {
        this.plugin = plugin;
        asyncScheduler = Bukkit.getAsyncScheduler();
        globalScheduler = Bukkit.getGlobalRegionScheduler();
    }

    @Override
    public void runTask(Player player, Runnable runnable) {
        if (player == null) {
            globalScheduler.run(plugin, task -> runnable.run());
        } else {
            player.getScheduler().run(plugin, task -> runnable.run(), null);
        }
    }

    @Override
    public void runTaskLater(Player player, Runnable runnable, long ticks) {
        if (ticks <= 0) {
            ticks = 1;
        }
        if (player == null) {
            globalScheduler.runDelayed(plugin, task -> runnable.run(), ticks);
        } else {
            player.getScheduler().runDelayed(plugin, task -> runnable.run(), null, ticks);
        }
    }

    @Override
    public void runTaskLaterAsync(Runnable runnable, long ticks) {
        if (ticks <= 0) {
            ticks = 1;
        }
        asyncScheduler.runDelayed(plugin, task -> runnable.run(), ticks * 50L, TimeUnit.MILLISECONDS);
    }
}
