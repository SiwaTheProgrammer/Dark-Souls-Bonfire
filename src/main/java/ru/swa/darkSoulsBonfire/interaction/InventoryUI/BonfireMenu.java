package ru.swa.darkSoulsBonfire.interaction.InventoryUI;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class BonfireMenu {
    public static final String TITLE = "Костер возрождения";

    public static final NamespacedKey MAIN_MENU_KEY = new NamespacedKey("bonfire_menu", "gui_button_id");
    public void open(Player player) {

        Component title = Component.text(TITLE);
        Inventory gui = Bukkit.createInventory(null,27, title);

        ItemStack teleportButton = InventoryUIManager.createButton(
                MAIN_MENU_KEY, Material.END_CRYSTAL, "teleport_button", "Перемещение",
                "Переместиться к другому костру"
        );

        gui.setItem(4,teleportButton);

        player.openInventory(gui);
    }

}
