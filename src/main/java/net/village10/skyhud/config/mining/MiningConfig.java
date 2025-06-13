package net.village10.skyhud.config.mining;

import dev.isxander.yacl3.api.ConfigCategory;
import net.minecraft.text.Text;
import net.village10.skyhud.util.Labels;

public class MiningConfig {
    public static ConfigCategory category() {
        return ConfigCategory.createBuilder()
                .name(Text.of("Mining"))
                .options(Labels.Label("Coming Soon!"))
                .build();
    }
}
