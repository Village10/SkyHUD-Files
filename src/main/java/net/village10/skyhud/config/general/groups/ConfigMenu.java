package net.village10.skyhud.config.general.groups;

import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.api.StateManager;
import dev.isxander.yacl3.api.controller.IntegerSliderControllerBuilder;
import net.minecraft.text.Text;
import net.village10.skyhud.config.Config;

import java.util.List;

public class ConfigMenu {
    public static OptionGroup group() {

        StateManager<Integer> configBackgroundOpacityState = StateManager.createSimple(
                66,
                () -> Config.INSTANCE.configBackgroundOpacity,
                val -> Config.INSTANCE.configBackgroundOpacity = val
        );

        Option<Integer> configBackgroundOpacitySlider = Option.<Integer>createBuilder()
                .name(Text.of("Config Background Opacity"))
                .description(OptionDescription.of(Text.of("Adjust the opacity of the config screen black background.")))
                .stateManager(configBackgroundOpacityState)
                .controller(opt -> IntegerSliderControllerBuilder.create(opt)
                        .range(0, 100)
                        .step(1)
                        .valueFormatter(val -> Text.literal(val + "%")))
                .build();

        return OptionGroup.createBuilder()
                .name(Text.of("Config Menu"))
                .options(List.of(configBackgroundOpacitySlider))
                .build();
    };
}
