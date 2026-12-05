package ru.swa.darkSoulsBonfire;

import org.bukkit.plugin.java.JavaPlugin;
import ru.swa.darkSoulsBonfire.InventoryUI.BonfireMenu;
import ru.swa.darkSoulsBonfire.InventoryUI.TeleportMenu;
import ru.swa.darkSoulsBonfire.application.SpawnPointService;
import ru.swa.darkSoulsBonfire.infrastructure.SpawnPointRepositoryInMemory;
import ru.swa.darkSoulsBonfire.listener.BonfireInteractionListener;
import ru.swa.darkSoulsBonfire.listener.BonfirePlaceListener;
import ru.swa.darkSoulsBonfire.listener.BonfireIgnitionListener;
import ru.swa.darkSoulsBonfire.listener.BonfireUIClickListener;

public final class DarkSoulsBonfire extends JavaPlugin {

    @Override
    public void onEnable() {

        SpawnPointRepositoryInMemory spawnPointRepository = new SpawnPointRepositoryInMemory();
        SpawnPointService spawnPointService = new SpawnPointService(spawnPointRepository);

        BonfireMenu bonfireMenu = new BonfireMenu();
        TeleportMenu teleportMenu = new TeleportMenu();

        getServer().getPluginManager().registerEvents(
                new BonfireIgnitionListener(), this);
        getServer().getPluginManager().registerEvents(
                new BonfirePlaceListener(), this);
        getServer().getPluginManager().registerEvents(
                new BonfireInteractionListener(bonfireMenu, spawnPointService), this);
        getServer().getPluginManager().registerEvents(
                new BonfireUIClickListener(teleportMenu, spawnPointService), this);


    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
