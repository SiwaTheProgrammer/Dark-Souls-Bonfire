package ru.swa.darkSoulsBonfire.interaction.InventoryUI;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

public class InventoryUIManager {
    public static ItemStack createButton(NamespacedKey buttonKey, Material material, String buttonId, String buttonName, String buttonDesc) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            Component label = Component.text(buttonName);
            Component desc = Component.text(buttonDesc);
            meta.displayName(label);
            meta.lore(List.of(desc));
            meta.getPersistentDataContainer().set(buttonKey, PersistentDataType.STRING, buttonId);
            item.setItemMeta(meta);
        }
        return item;
    }
}
