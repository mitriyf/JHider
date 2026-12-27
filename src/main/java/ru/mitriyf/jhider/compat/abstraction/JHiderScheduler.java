package ru.mitriyf.jhider.compat.abstraction;

import org.bukkit.entity.Player;

public interface JHiderScheduler {
    void runTask(Player player, Runnable runnable);

    void runTaskLater(Player player, Runnable runnable, long ticks);

    void runTaskLaterAsync(Runnable runnable, long ticks);
}
