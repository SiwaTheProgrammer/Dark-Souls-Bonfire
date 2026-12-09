package ru.swa.darkSoulsBonfire.interaction;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;

public class LocationFinder {

    public static Location findSpotNear(Location base) {
        World world = base.getWorld();
        int[][] offsets = { {1,0}, {-1,0}, {0,1}, {0,-1} };

        for (int[] o : offsets) {
            Location candidate = base.clone().add(o[0], 0, o[1]);
            Block feet = world.getBlockAt(candidate);
            Block head = world.getBlockAt(candidate.clone().add(0, 1, 0));

            if (feet.isPassable() && head.isPassable()) {
                // ставим игрока в центр блока, а не на его угол
                candidate.add(0.5, 0, 0.5);
                // поворачиваем игрока лицом к костру
                candidate.setDirection(base.toVector().subtract(candidate.toVector()));
                return candidate;
            }
        }
        // если свободного места нет — телепортируем на костёр (fallback)
        return base.clone().add(0.5, 1, 0.5);
    }
}
