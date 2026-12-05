package ru.swa.darkSoulsBonfire.domain;

import java.util.UUID;

public record BFSpawnPoint (UUID worldId, int x, int y, int z){
}
