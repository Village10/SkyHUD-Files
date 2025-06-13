package net.village10.skyhud.config.dungeons;

import dev.isxander.yacl3.api.ConfigCategory;
import net.minecraft.text.Text;
import net.village10.skyhud.util.Labels;

public class DungeonsConfig {
    public static ConfigCategory category() {
        return ConfigCategory.createBuilder()
                .name(Text.of("Dungeons"))
                .options(Labels.Label("Coming Soon!"))
                .build();
    }
}
