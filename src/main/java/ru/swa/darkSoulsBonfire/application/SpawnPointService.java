package ru.swa.darkSoulsBonfire.application;

import org.bukkit.block.Campfire;
import org.bukkit.entity.Player;
import ru.swa.darkSoulsBonfire.domain.BFSpawnPoint;
import ru.swa.darkSoulsBonfire.domain.PlayerData;
import ru.swa.darkSoulsBonfire.domain.SpawnPointRepository;

import java.util.*;

public class SpawnPointService {

    private final SpawnPointRepository spRepository;

    public SpawnPointService(SpawnPointRepository SPRepository) {
        this.spRepository = SPRepository;
    }

    public void addBonfireToPlayer(Campfire campfire, Player player) {

        UUID playerID = player.getUniqueId();

        if (spRepository.findAll().isPresent()) {
            PlayerData data = spRepository.findAll().get().get(playerID);
            if (data == null) {
                addNewSPSet(playerID, campfire);
                return;
            }
            Set<BFSpawnPoint> spawnPoints = data.spawnPoints();

            BFSpawnPoint spawnPoint = new BFSpawnPoint(campfire.getWorld().getUID(), campfire.getX(), campfire.getY(), campfire.getZ());
            spawnPoints.add(spawnPoint);
            spRepository.remove(playerID);

            PlayerData newData = new PlayerData(spawnPoints,data.activeSpawnPoint() == null ? spawnPoint : data.activeSpawnPoint());

            spRepository.save(playerID, newData);
        } else {
            addNewSPSet(playerID, campfire);
        }

    }

    public BFSpawnPoint getActiveSP (Player player) {
        UUID playerId = player.getUniqueId();
        return spRepository.findAll()
                .map(map -> map.get(playerId))
                .map(PlayerData::activeSpawnPoint)
                .orElse(null);
    }

    public Set<BFSpawnPoint> getAllSP(Player player) {
        UUID playerId = player.getUniqueId();
        return spRepository.findAll()
                .map(map -> map.get(playerId))
                .map(PlayerData::spawnPoints)
                .orElse(Collections.emptySet());
    }

    public void setActiveSP(Campfire campfire, Player player) {
        UUID playerID = player.getUniqueId();

        if (spRepository.findAll().isPresent()) {
            PlayerData data = spRepository.findAll().get().get(playerID);

            if (data == null) {
                return;
            }

            Set<BFSpawnPoint> spawnPoints = data.spawnPoints();

            BFSpawnPoint spawnPoint = new BFSpawnPoint(campfire.getWorld().getUID(), campfire.getX(), campfire.getY(), campfire.getZ());
            spRepository.remove(playerID);

            PlayerData newData = new PlayerData(spawnPoints,spawnPoint);

            spRepository.save(playerID, newData);
        } else {
            addBonfireToPlayer(campfire,player);
        }

    }

    public void removeSpawnPointFromAllPlayers(Campfire campfire) {
        BFSpawnPoint target = new BFSpawnPoint(campfire.getWorld().getUID(), campfire.getX(), campfire.getY(), campfire.getZ());
        spRepository.findAll().ifPresent(map ->
                map.forEach((playerId, data) -> {
                    Set<BFSpawnPoint> points = data.spawnPoints();
                    if (points == null || points.isEmpty()) return;

                    if (!points.remove(target)) return;

                    BFSpawnPoint active = data.activeSpawnPoint();
                    BFSpawnPoint newActive = target.equals(active) ? null : active;

                    spRepository.remove(playerId);
                    spRepository.save(playerId, new PlayerData(points, newActive));
                })
        );
    }

    private void addNewSPSet(UUID playerID, Campfire campfire) {
        Set<BFSpawnPoint> spawnPoints = new HashSet<>();
        BFSpawnPoint spawnPoint = new BFSpawnPoint(campfire.getWorld().getUID(), campfire.getX(), campfire.getY(), campfire.getZ());

        spawnPoints.add(spawnPoint);
        PlayerData data = new PlayerData(spawnPoints,spawnPoint);

        spRepository.save(playerID, data);
    }

}
