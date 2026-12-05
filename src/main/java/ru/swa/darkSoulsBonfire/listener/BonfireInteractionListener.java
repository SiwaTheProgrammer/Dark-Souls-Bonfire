package ru.swa.darkSoulsBonfire.listener;

import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.block.Campfire;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import ru.swa.darkSoulsBonfire.InventoryUI.BonfireMenu;
import ru.swa.darkSoulsBonfire.InventoryUI.TeleportMenu;
import ru.swa.darkSoulsBonfire.application.SpawnPointService;

public class BonfireInteractionListener implements Listener {

    private final BonfireMenu bonfireMenu;
    private final SpawnPointService service;

    public BonfireInteractionListener(BonfireMenu bonfireMenu, SpawnPointService service) {
        this.bonfireMenu = bonfireMenu;
        this.service = service;
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {

        Player player = event.getPlayer();

        if (event.isBlockInHand()) return;

        if (event.getClickedBlock() instanceof Campfire campfire) {

            service.addBonfireToPlayer(campfire, player);
            bonfireMenu.open(player);
            player.setRespawnLocation(campfire.getLocation());
            player.playSound(
                    campfire.getLocation(),
                    Sound.BLOCK_PORTAL_AMBIENT,
                    SoundCategory.MASTER,
                    1.0f,
                    0.7f
            );

        }
    }
}
