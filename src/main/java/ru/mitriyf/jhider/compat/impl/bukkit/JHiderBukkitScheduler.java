package ru.mitriyf.jhider.compat.impl.bukkit;

import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitScheduler;
import ru.mitriyf.jhider.JHider;
import ru.mitriyf.jhider.compat.abstraction.JHiderScheduler;

public class JHiderBukkitScheduler implements JHiderScheduler {
    private final JHider plugin;
    private final BukkitScheduler scheduler;

    public JHiderBukkitScheduler(JHider plugin) {
        this.plugin = plugin;
        scheduler = plugin.getServer().getScheduler();
    }

    @Override
    public void runTask(Player player, Runnable runnable) {
        scheduler.runTask(plugin, runnable);
    }

    @Override
    public void runTaskLater(Player player, Runnable runnable, long ticks) {
        scheduler.runTaskLater(plugin, runnable, ticks);
    }

    @Override
    public void runTaskLaterAsync(Runnable runnable, long ticks) {
        scheduler.runTaskLaterAsynchronously(plugin, runnable, ticks);
    }
}
