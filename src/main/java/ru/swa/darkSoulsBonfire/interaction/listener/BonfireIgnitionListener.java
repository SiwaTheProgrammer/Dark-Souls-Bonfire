package ru.swa.darkSoulsBonfire.interaction.listener;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockIgniteEvent;

import java.time.Duration;

public class BonfireIgnitionListener implements Listener {

    @EventHandler
    public void onBlockIgnite(BlockIgniteEvent event) {
        if (!(event.getIgnitingEntity() instanceof Player player))
            return;


        if (event.getBlock().getType() != Material.CAMPFIRE) return;

        Component mainTitle = Component.text("КОСТЕР ЗАЖЖЕН", TextColor.fromHexString("#FDCB4D"));
        Component subtitle = Component.text("", TextColor.fromHexString("#FDCB4D"));

        Title.Times times = Title.Times.times(
                Duration.ofMillis(500),  // fade-in
                Duration.ofMillis(3000), // stay
                Duration.ofMillis(1000)  // fade-out
        );

        Title title = Title.title(mainTitle,subtitle,times);
        player.showTitle(title);
        player.playSound(
                event.getBlock().getLocation(),
                Sound.BLOCK_RESPAWN_ANCHOR_SET_SPAWN,
                SoundCategory.MASTER,
                1.0f,
                0.75f
        );
    }
}
