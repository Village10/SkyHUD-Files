package net.village10.skyhud.config;

import dev.isxander.yacl3.api.*;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.village10.skyhud.config.dungeons.DungeonsConfig;
import net.village10.skyhud.config.farming.FarmingConfig;
import net.village10.skyhud.config.general.GeneralConfig;
import net.village10.skyhud.config.mining.MiningConfig;
import net.village10.skyhud.config.misc.MiscConfig;
import java.util.List;

public class ConfigScreen {
    // Stores YetAnotherConfig instance here
    private static final YetAnotherConfigLib CONFIG = buildConfig();

    private static YetAnotherConfigLib buildConfig() {
        List<ConfigCategory> categories = List.of(
                GeneralConfig.category(),
                MiningConfig.category(),
                FarmingConfig.category(),
                DungeonsConfig.category(),
                MiscConfig.category()
        );

        return YetAnotherConfigLib.createBuilder()
                .title(Text.of("SkyHUD Config"))
                .categories(categories)
                .save(Config.INSTANCE::save)
                .build();
    }

    // Generates the screen with the stored config
    public static Screen create(Screen parent) {
        return CONFIG.generateScreen(parent);
    }

    // Returns Config
    public static YetAnotherConfigLib getConfig() {
        return CONFIG;
    }
}