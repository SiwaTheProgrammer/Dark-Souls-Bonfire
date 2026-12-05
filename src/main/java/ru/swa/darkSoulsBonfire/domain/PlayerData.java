package ru.swa.darkSoulsBonfire.domain;

import java.util.Set;

public record PlayerData(Set<BFSpawnPoint> spawnPoints, BFSpawnPoint activeSpawnPoint) {
}
