package ru.swa.darkSoulsBonfire.interaction.listener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import ru.swa.darkSoulsBonfire.interaction.InventoryUI.BonfireMenu;
import ru.swa.darkSoulsBonfire.interaction.InventoryUI.TeleportMenu;
import ru.swa.darkSoulsBonfire.application.SpawnPointService;

public class MainMenuClickListener implements Listener {

    private final TeleportMenu teleportMenu;
    private final SpawnPointService service;

    public MainMenuClickListener(TeleportMenu teleportMenu, SpawnPointService service) {
        this.teleportMenu = teleportMenu;
        this.service = service;
    }

    @EventHandler
    public void onItemClicked(InventoryClickEvent event) {

        if (!event.getInventory().getType().name().equals(BonfireMenu.TITLE)) return;
        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || !clicked.hasItemMeta()) {
            return;
        }

        event.setCancelled(true);


        String id = clicked.getItemMeta().getPersistentDataContainer().get(BonfireMenu.MAIN_MENU_KEY, PersistentDataType.STRING);
        if (id != null) {
            switch (id) {
                case "teleport_button" :
                    event.getWhoClicked().closeInventory();
                    Player player = (Player) event.getWhoClicked();
                    teleportMenu.open(player,service.getAllSP(player));
                    break;
                case "repair_button" :
                    break;
            }
        }
    }
}
