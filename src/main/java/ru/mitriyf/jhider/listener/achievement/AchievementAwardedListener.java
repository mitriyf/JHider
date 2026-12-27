package ru.mitriyf.jhider.listener.achievement;

import org.bukkit.entity.Player;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerEvent;
import ru.mitriyf.jhider.JHider;
import ru.mitriyf.jhider.utils.Utils;
import ru.mitriyf.jhider.values.Values;

public class AchievementAwardedListener implements Listener {
    private final Values values;
    private final Utils utils;

    @SuppressWarnings("unchecked")
    public AchievementAwardedListener(JHider plugin) {
        values = plugin.getValues();
        utils = plugin.getUtils();
        try {
            Class<? extends PlayerEvent> eventClass = (Class<? extends PlayerEvent>) Class.forName("org.bukkit.event.player.PlayerAchievementAwardedEvent");
            plugin.getServer().getPluginManager().registerEvent(eventClass, this, EventPriority.MONITOR, (listener, event) -> {
                if (eventClass.isInstance(event)) {
                    onPlayerAchievementAwarded((PlayerEvent) event);
                }
            }, plugin, true);
        } catch (Exception ignored) {
        }
    }

    public void onPlayerAchievementAwarded(PlayerEvent e) {
        Player player = e.getPlayer();
        if (values.getWorldsList().notContainsWorld(player.getWorld())) {
            return;
        }
        if (values.isMessageAchievement()) {
            utils.sendMessage(player, values.getAAchievement());
        }
    }
}