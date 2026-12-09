package ru.swa.darkSoulsBonfire.interaction.listener;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.block.Campfire;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import ru.swa.darkSoulsBonfire.interaction.inventoryUI.TeleportMenu;
import ru.swa.darkSoulsBonfire.application.SpawnPointService;
import ru.swa.darkSoulsBonfire.domain.BFSpawnPoint;

import java.util.List;
import java.util.Objects;

public class TeleportMenuClickListener implements Listener {
    private final SpawnPointService service;
    private final TeleportMenu teleportMenu;

    public TeleportMenuClickListener(SpawnPointService service, TeleportMenu bonfireMenu) {
        this.service = service;
        this.teleportMenu = bonfireMenu;
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!event.getView().title().equals(Component.text(TeleportMenu.TITLE))) {
            return;
        }
        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || !clicked.hasItemMeta()) {
            return;
        }

        event.setCancelled(true);

        Player player = (Player) event.getWhoClicked();

        String id = clicked.getItemMeta().getPersistentDataContainer().get(teleportMenu.teleportMenuKey, PersistentDataType.STRING);
        if (id != null) {
            int spId = Integer.parseInt(List.of(id.split("_")).getLast());
            BFSpawnPoint sp = service.getAllSP(player)
                    .stream()
                    .skip(spId)
                    .findFirst()
                    .orElse(null);

            assert sp != null;
            Location loc = new Location(Bukkit.getWorld(sp.worldId()),sp.x(),sp.y(),sp.z());
            player.teleport(loc);
            player.setRespawnLocation(loc);
            player.closeInventory();
            try {
                Campfire campfire = (Campfire) Objects.requireNonNull(Bukkit.getWorld(sp.worldId())).getBlockAt(loc);
                service.setActiveSP(campfire,player);

            } catch (NullPointerException e) {
                throw new RuntimeException(e);
            }

        }
    }
}
