package ru.swa.darkSoulsBonfire.infrastructure;

import ru.swa.darkSoulsBonfire.domain.PlayerData;
import ru.swa.darkSoulsBonfire.domain.SpawnPointRepository;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class SpawnPointRepositoryInMemory implements SpawnPointRepository {

    private final Map<UUID, PlayerData> players = new ConcurrentHashMap<>();

    @Override
    public void save(UUID uuid, PlayerData data) {
        players.put(uuid, data);
    }

    @Override
    public Optional<Map<UUID, PlayerData>> findAll() {
        return Optional.of(Map.copyOf(players));
    }

    @Override
    public void remove(UUID uuid) {
        players.remove(uuid);
    }
}
