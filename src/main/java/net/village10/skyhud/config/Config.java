package net.village10.skyhud.config;

import io.github.notenoughupdates.moulconfig.managed.ManagedConfig;

import java.io.File;

public class Config {

    // Make it static so there's only one ManagedConfig instance shared everywhere
    private static final File configFile = new File("config/skyhud.json");

    // Static ManagedConfig instance
    private static final ManagedConfig<ConfigOptions> managedConfig = ManagedConfig.create(configFile, ConfigOptions.class);

    // Public getter so other classes can access the managed config instance
    public static ManagedConfig<ConfigOptions> getManagedConfig() {
        return managedConfig;
    }

    // Optionally, convenience method to get the actual Config instance
    public static ConfigOptions getConfig() {
        return managedConfig.getInstance();
    }
}