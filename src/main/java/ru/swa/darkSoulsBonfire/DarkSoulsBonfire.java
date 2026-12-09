package ru.swa.darkSoulsBonfire;

import org.bukkit.plugin.java.JavaPlugin;
import ru.swa.darkSoulsBonfire.domain.SpawnPointRepository;
import ru.swa.darkSoulsBonfire.infrastructure.JsonSpawnPointRepository;
import ru.swa.darkSoulsBonfire.interaction.inventoryUI.BonfireMenu;
import ru.swa.darkSoulsBonfire.interaction.inventoryUI.TeleportMenu;
import ru.swa.darkSoulsBonfire.application.SpawnPointService;
import ru.swa.darkSoulsBonfire.interaction.listener.*;

public final class DarkSoulsBonfire extends JavaPlugin {


    private final SpawnPointRepository spawnPointRepository = new JsonSpawnPointRepository(this);

    @Override
    public void onEnable() {

        SpawnPointService spawnPointService = new SpawnPointService(spawnPointRepository);

        BonfireMenu bonfireMenu = new BonfireMenu(this);
        TeleportMenu teleportMenu = new TeleportMenu(this);
        getServer().getPluginManager().registerEvents(
                new BonfireIgnitionListener(spawnPointService), this);
        getServer().getPluginManager().registerEvents(
                new BonfirePlaceListener(), this);
        getServer().getPluginManager().registerEvents(
                new BonfireInteractionListener(bonfireMenu, spawnPointService), this);
        getServer().getPluginManager().registerEvents(
                new MainMenuClickListener(teleportMenu,bonfireMenu, spawnPointService), this);
        getServer().getPluginManager().registerEvents(
                new TeleportMenuClickListener(spawnPointService,teleportMenu), this);
        getServer().getPluginManager().registerEvents(
                new RespawnListener(spawnPointService), this);
        getServer().getPluginManager().registerEvents(
                new BonfireBreakListener(spawnPointService), this);
    }

    @Override
    public void onDisable() {
        if (spawnPointRepository instanceof JsonSpawnPointRepository) {
            ((JsonSpawnPointRepository) spawnPointRepository).saveSync();
        }
    }
}
