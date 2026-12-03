package ru.swa.darkSoulsBonfire.InventoryUI;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

import java.awt.*;

public class BonfireMainUI {
    public static final String TITLE = "Костер возрождения";
    public void open(Player player) {

        Component title = Component.text(TITLE);
        Inventory gui = Bukkit.createInventory(null,27, title);

        //todo: buttons from ds3

        player.openInventory(gui);
    }

}
