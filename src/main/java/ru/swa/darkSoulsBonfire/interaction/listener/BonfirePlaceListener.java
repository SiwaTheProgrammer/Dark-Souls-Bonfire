package ru.swa.darkSoulsBonfire.interaction.listener;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.type.Campfire;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;

public class BonfirePlaceListener implements Listener {

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {

        Block block = event.getBlock();
        if (!(block.getBlockData() instanceof Campfire campfire)) return;
        if (event.getPlayer().getInventory().getItemInMainHand().getType() == Material.FLINT_AND_STEEL) return;

        campfire.setLit(false);
        block.setBlockData(campfire);
    }
}
