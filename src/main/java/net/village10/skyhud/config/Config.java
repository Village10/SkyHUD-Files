package net.village10.skyhud.config;

import io.github.notenoughupdates.moulconfig.gui.GuiElementWrapper;
import io.github.notenoughupdates.moulconfig.managed.ManagedConfig;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

import java.io.File;

public class Config {

    private static final File configFile = new File("config/skyhud.json");

    private static final ManagedConfig<ConfigOptions> managedConfig = ManagedConfig.create(configFile, ConfigOptions.class);

    private static boolean wasInConfigScreen = false;

    public static void init() {
        managedConfig.reloadFromFile();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.world == null) return;

            boolean isInConfigScreen = client.currentScreen instanceof GuiElementWrapper;

            if (wasInConfigScreen && !isInConfigScreen) {
                Config.save();
            }

            wasInConfigScreen = isInConfigScreen;
        });
    }

    public static void save() {
        managedConfig.saveToFile();
    }

    public static ManagedConfig<ConfigOptions> getManagedConfig() {
        return managedConfig;
    }

    public static ConfigOptions getConfig() {
        return managedConfig.getInstance();
    }
}