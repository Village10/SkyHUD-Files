package net.village10.skyhud.config.farming;

import dev.isxander.yacl3.api.ConfigCategory;
import net.minecraft.text.Text;
import net.village10.skyhud.util.Labels;

public class FarmingConfig {
    public static ConfigCategory category() {
        return ConfigCategory.createBuilder()
                .name(Text.of("Farming"))
                .options(Labels.Label("Coming Soon!"))
                .build();
    }
}
