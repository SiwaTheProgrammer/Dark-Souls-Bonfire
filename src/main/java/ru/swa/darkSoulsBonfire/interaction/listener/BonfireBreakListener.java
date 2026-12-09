package ru.swa.darkSoulsBonfire.interaction.listener;

import org.bukkit.block.Campfire;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import ru.swa.darkSoulsBonfire.application.SpawnPointService;

public class BonfireBreakListener implements Listener {

    private final SpawnPointService service;

    public BonfireBreakListener(SpawnPointService service) {
        this.service = service;
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        if (!(event.getBlock().getState() instanceof Campfire campfireState)) return;
        service.removeSpawnPointFromAllPlayers(campfireState);
    }
}
