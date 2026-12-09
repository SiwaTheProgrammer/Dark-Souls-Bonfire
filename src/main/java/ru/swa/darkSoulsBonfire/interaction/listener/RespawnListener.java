package ru.swa.darkSoulsBonfire.interaction.listener;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerRespawnEvent;
import ru.swa.darkSoulsBonfire.application.SpawnPointService;
import ru.swa.darkSoulsBonfire.domain.BFSpawnPoint;
import ru.swa.darkSoulsBonfire.interaction.LocationFinder;

public class RespawnListener implements Listener {

    private final SpawnPointService service;

    public RespawnListener(SpawnPointService service) {
        this.service = service;
    }

    @EventHandler
    public void onPlayerRespawn(PlayerRespawnEvent event) {

        Player player = event.getPlayer();
        BFSpawnPoint sp = service.getActiveSP(player);

        if (sp == null) return;
        Location loc = new Location(Bukkit.getWorld(sp.worldId()),sp.x(),sp.y(),sp.z());

        player.setRespawnLocation(LocationFinder.findSpotNear(loc),true);

    }
}
