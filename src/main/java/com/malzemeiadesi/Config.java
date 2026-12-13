package com.malzemeiadesi;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class Config {
    /** Alet türü (eşya etiketi) -> geri verilecek miktar. 0.5 = %50 ihtimalle 1 tane. */
    public Map<String, Double> tools = new LinkedHashMap<>();
    /** Ana malzeme yerine başka bir eşya ver. */
    public Map<String, String> materialReplacements = new LinkedHashMap<>();
    /** Tek tek eşyalar için özel ayar. */
    public Map<String, Entry> itemOverrides = new LinkedHashMap<>();

    public static class Entry {
        public String material;
        public double amount;
    }

    private static final Logger LOG = LoggerFactory.getLogger("malzemeiadesi");
    private static Config instance;

    public static synchronized Config get() {
        if (instance == null) instance = load();
        return instance;
    }

    private static Config defaults() {
        Config c = new Config();
        c.tools.put("#minecraft:pickaxes", 2.0);
        c.tools.put("#minecraft:axes", 2.0);
        c.tools.put("#minecraft:swords", 1.0);
        c.tools.put("#minecraft:hoes", 1.0);
        c.tools.put("#minecraft:shovels", 0.5);
        c.tools.put("#minecraft:spears", 0.5);
        c.materialReplacements.put("minecraft:netherite_ingot", "minecraft:diamond");
        return c;
    }

    private static Config load() {
        Path file = FabricLoader.getInstance().getConfigDir().resolve("malzemeiadesi.json");
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try {
            if (Files.exists(file)) {
                Config c = gson.fromJson(Files.readString(file), Config.class);
                if (c != null && c.tools != null && c.materialReplacements != null && c.itemOverrides != null) {
                    return c;
                }
                LOG.warn("Ayar dosyası eksik, varsayılanlar kullanılıyor: {}", file);
            } else {
                Files.writeString(file, gson.toJson(defaults()));
            }
        } catch (Exception e) {
            LOG.warn("Ayar dosyası okunamadı, varsayılanlar kullanılıyor: {}", file, e);
        }
        return defaults();
    }
}
