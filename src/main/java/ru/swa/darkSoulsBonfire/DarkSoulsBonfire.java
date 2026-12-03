package ru.swa.darkSoulsBonfire;

import org.bukkit.plugin.java.JavaPlugin;
import ru.swa.darkSoulsBonfire.InventoryUI.BonfireMainUI;
import ru.swa.darkSoulsBonfire.listener.BonfireInteractionListener;
import ru.swa.darkSoulsBonfire.listener.BonfirePlaceListener;
import ru.swa.darkSoulsBonfire.listener.BonfireIgnitionListener;

public final class DarkSoulsBonfire extends JavaPlugin {

    @Override
    public void onEnable() {

        BonfireMainUI bonfireMainUI = new BonfireMainUI();

        getServer().getPluginManager().registerEvents(
                new BonfireIgnitionListener(), this);
        getServer().getPluginManager().registerEvents(
                new BonfirePlaceListener(), this);
        getServer().getPluginManager().registerEvents(
                new BonfireInteractionListener(bonfireMainUI), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
