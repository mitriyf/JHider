package ru.mitriyf.jhider.utils.locales.impl;

import org.bukkit.entity.Player;
import ru.mitriyf.jhider.utils.locales.Locale;

import java.lang.reflect.Method;

public class Locale12 implements Locale {
    @Override
    public String player(Player player) {
        try {
            Object spigot = player.getClass().getMethod("spigot").invoke(player);
            Method getLocale = spigot.getClass().getMethod("getLocale");
            getLocale.setAccessible(true);
            return ((String) getLocale.invoke(spigot)).toLowerCase();
        } catch (Exception ignored) {
            return "en_us";
        }
    }
}
