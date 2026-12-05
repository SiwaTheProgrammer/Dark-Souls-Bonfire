package ru.swa.darkSoulsBonfire.domain;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public interface SpawnPointRepository {
    Optional<Map<UUID,PlayerData>> findAll();
    void save(UUID uuid, PlayerData data);
    void remove(UUID uuid);
}
