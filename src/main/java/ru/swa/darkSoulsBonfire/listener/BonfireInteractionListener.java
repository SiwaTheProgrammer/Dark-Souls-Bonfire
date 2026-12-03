package ru.swa.darkSoulsBonfire.listener;

import org.bukkit.block.Campfire;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import ru.swa.darkSoulsBonfire.InventoryUI.BonfireMainUI;

public class BonfireInteractionListener implements Listener {

    private final BonfireMainUI bonfireMainUI;

    public BonfireInteractionListener(BonfireMainUI bonfireMainUI) {
        this.bonfireMainUI = bonfireMainUI;
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {

        if (event.isBlockInHand()) return;

        if (event.getClickedBlock() instanceof Campfire) {
            bonfireMainUI.open(event.getPlayer());
        }
    }
}
