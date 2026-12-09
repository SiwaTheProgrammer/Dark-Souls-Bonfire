package ru.swa.darkSoulsBonfire.interaction.listener;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import ru.swa.darkSoulsBonfire.interaction.inventoryUI.BonfireMenu;
import ru.swa.darkSoulsBonfire.interaction.inventoryUI.TeleportMenu;
import ru.swa.darkSoulsBonfire.application.SpawnPointService;

public class MainMenuClickListener implements Listener {

    private final TeleportMenu teleportMenu;
    private final BonfireMenu bonfireMenu;
    private final SpawnPointService service;

    public MainMenuClickListener(TeleportMenu teleportMenu,BonfireMenu bonfireMenu, SpawnPointService service) {
        this.teleportMenu = teleportMenu;
        this.bonfireMenu = bonfireMenu;
        this.service = service;
    }

    @EventHandler
    public void onItemClicked(InventoryClickEvent event) {

        if (!event.getView().title().equals(Component.text(BonfireMenu.TITLE))) {
            return;
        }
        ItemStack clicked = event.getCurrentItem();

        event.setCancelled(true);

        if (clicked == null || !clicked.hasItemMeta()) {
            return;
        }

        String id = clicked.getItemMeta().getPersistentDataContainer().get(bonfireMenu.mainMenuKey, PersistentDataType.STRING);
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
