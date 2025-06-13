package net.village10.skyhud.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Config {
    public static Config INSTANCE = new Config();

    public boolean coordinates = true;
    public boolean hud = true;
    public boolean skills = false;
    public int configBackgroundOpacity = 66;
    public int hudPadding = 4;
    public int hudBackgroundOpacity = 50;
    public int hudTextSize = 9;
    public int hudSpacing = 2;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static File configFile;

    public static void init(File configDir) {
        configFile = new File(configDir, "skyhud_config.json");
        INSTANCE.load();
    }

    public void load() {
        if (configFile.exists()) {
            try (FileReader reader = new FileReader(configFile)) {
                Config loaded = GSON.fromJson(reader, Config.class);
                if (loaded != null) {
                    Config.INSTANCE = loaded;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void save() {
        try (FileWriter writer = new FileWriter(configFile)) {
            GSON.toJson(this, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
