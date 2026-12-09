package ru.swa.darkSoulsBonfire.infrastructure;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import ru.swa.darkSoulsBonfire.domain.PlayerData;
import ru.swa.darkSoulsBonfire.domain.SpawnPointRepository;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

public class JsonSpawnPointRepository implements SpawnPointRepository {
    private final JavaPlugin plugin;
    private final File file;
    private final Gson gson;
    private final Map<UUID, PlayerData> cache = new ConcurrentHashMap<>();

    // Тип для десериализации Map<UUID, PlayerData>
    private static final Type MAP_TYPE = new TypeToken<@NotNull Map<UUID, PlayerData>>()  {}.getType();

    public JsonSpawnPointRepository(JavaPlugin plugin) {
        this.plugin = plugin;
        this.file = new File(plugin.getDataFolder(), "spawnpoints.json");

        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .disableHtmlEscaping()
                .create();

        loadFromFile();
    }

    private void loadFromFile() {

        try {

            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            String json = Files.readString(file.toPath(), StandardCharsets.UTF_8).trim();
            if (json.isEmpty())
                return;

            Map<UUID,PlayerData> loaded = gson.fromJson(json, MAP_TYPE);
            if (loaded != null)
                cache.putAll(loaded);
        } catch (IOException e) {
            plugin.getLogger().log(Level.SEVERE ,"Не удалось загрузить spawnpoints.json", e);
        }
    }


    @Override
    public Optional<Map<UUID, PlayerData>> findAll() {
        if (cache.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(Collections.unmodifiableMap(cache));
    }

    @Override
    public void save(UUID uuid, PlayerData data) {
        cache.put(uuid, data);
        saveAsync();
    }

    @Override
    public void remove(UUID uuid) {
        if (cache.remove(uuid) != null)
            saveAsync();
    }

    private void saveAsync() {
        String json = gson.toJson(cache, MAP_TYPE);

        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> writeToFile(json));
    }
    public void saveSync() {
        String json = gson.toJson(cache, MAP_TYPE);
        writeToFile(json);
    }


    private synchronized void writeToFile(String json) {
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            Files.writeString(file.toPath(),json, StandardCharsets.UTF_8);
        } catch (IOException e) {
            plugin.getLogger().severe("Ошибка сохранения spawnpoints.json: " + e.getMessage());
        }
    }
}
