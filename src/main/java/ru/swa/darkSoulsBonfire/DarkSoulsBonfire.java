package ru.swa.darkSoulsBonfire;

import org.bukkit.plugin.java.JavaPlugin;
import ru.swa.darkSoulsBonfire.listener.BonfireIgnitionListener;

public final class DarkSoulsBonfire extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new BonfireIgnitionListener(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
