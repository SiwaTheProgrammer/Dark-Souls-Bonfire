package ru.swa.darkSoulsBonfire.interaction.listener;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.block.data.type.Campfire;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockIgniteEvent;

import java.time.Duration;

public class BonfireIgnitionListener implements Listener {

    private static final TextColor GOLD = TextColor.fromHexString("#FDCB4D");

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBlockIgnite(BlockIgniteEvent event) {
           if (!(event.getBlock().getBlockData() instanceof Campfire)) return;

      if (event.getCause() != BlockIgniteEvent.IgniteCause.FLINT_AND_STEEL) return;

      Player player = event.getPlayer();
      if (player == null) return;

      Component mainTitle = Component.text("КОСТЕР ЗАЖЖЕН", GOLD);
      Component subtitle  = Component.empty();
      Title.Times times = Title.Times.times(
              Duration.ofMillis(500),
              Duration.ofMillis(3000),
              Duration.ofMillis(1000)
      );
      player.showTitle(Title.title(mainTitle, subtitle, times));

      player.playSound(
              player.getLocation(),
              Sound.BLOCK_RESPAWN_ANCHOR_SET_SPAWN,
              SoundCategory.MASTER,
              1.0f,
              0.75f
      );
    }
}