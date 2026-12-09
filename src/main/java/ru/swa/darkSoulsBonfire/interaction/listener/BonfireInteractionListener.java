package ru.swa.darkSoulsBonfire.interaction.listener;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.block.Block;
import org.bukkit.block.Campfire;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import ru.swa.darkSoulsBonfire.interaction.LocationFinder;
import ru.swa.darkSoulsBonfire.interaction.inventoryUI.BonfireMenu;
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

        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) return;

        Block block = event.getClickedBlock();
        if (block == null) return;

        if (!(block.getBlockData() instanceof org.bukkit.block.data.type.Campfire data) || !data.isLit()) return;

        Material type = block.getType();
        if (type != Material.CAMPFIRE) return;

        Player player = event.getPlayer();

        if (event.isBlockInHand()) return;

        Location loc = block.getLocation();

        if (!(block.getState() instanceof Campfire campfireState)) return;
        service.setActiveSP(campfireState,player);
        bonfireMenu.open(player);
        player.setRespawnLocation(LocationFinder.findSpotNear(loc),true);
        player.playSound(loc, Sound.BLOCK_PORTAL_AMBIENT, SoundCategory.MASTER, 1.0f, 0.7f);
        player.sendMessage("Точка возрождения установлена");
        event.setCancelled(true);
    }
}
