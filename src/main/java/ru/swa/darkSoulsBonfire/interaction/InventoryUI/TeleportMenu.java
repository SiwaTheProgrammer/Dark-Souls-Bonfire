package ru.swa.darkSoulsBonfire.interaction.InventoryUI;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import ru.swa.darkSoulsBonfire.domain.BFSpawnPoint;

import java.util.Set;

public class TeleportMenu {

    public static final String TITLE = "Перемещение";
    public static final NamespacedKey TELEPORT_MENU_KEY = new NamespacedKey("teleport_menu", "gui_button_id");


    public void open(Player player, Set<BFSpawnPoint> spawnPoints) {

        Component title = Component.text(TITLE);
        Inventory gui = Bukkit.createInventory(null,27, title);

        int i = 0;
        for (var sp : spawnPoints) {
            ItemStack item =  InventoryUIManager.createButton(
                    TELEPORT_MENU_KEY, Material.CAMPFIRE,
                    "teleport_point_" + i,
                    "Костер #" + i + 1,
                    "Переместиться на костёр в координатах (" + sp.x() + ", " + sp.y() + ", " + sp.z() + ")"
                    );
            gui.setItem(i, item);
            i++;
        }
        player.openInventory(gui);
    }
}
