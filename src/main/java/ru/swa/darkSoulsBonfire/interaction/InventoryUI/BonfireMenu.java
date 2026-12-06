package ru.swa.darkSoulsBonfire.interaction.InventoryUI;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class BonfireMenu {
    public static final String TITLE = "Костер возрождения";

    public final NamespacedKey mainMenuKey;

    public BonfireMenu(Plugin plugin) {
        this.mainMenuKey = new NamespacedKey(plugin, "bonfire_gui_button");
    }

    public void open(Player player) {

        Component title = Component.text(TITLE);
        Inventory gui = Bukkit.createInventory(null,27, title);

        ItemStack teleportButton = InventoryUIManager.createButton(
                mainMenuKey, Material.END_CRYSTAL, "teleport_button", "Перемещение",
                "Переместиться к другому костру"
        );

        gui.setItem(4,teleportButton);

        player.openInventory(gui);
    }

}
