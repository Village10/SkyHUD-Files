package net.village10.skyhud.config.general.groups;

import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.api.StateManager;
import dev.isxander.yacl3.api.controller.IntegerSliderControllerBuilder;
import net.minecraft.text.Text;
import net.village10.skyhud.config.Config;

import java.util.List;

public class HudMisc {
    public static OptionGroup group() {

        StateManager<Integer> hudTextSizeState = StateManager.createSimple(
                9,
                () -> Config.INSTANCE.hudTextSize,
                val -> Config.INSTANCE.hudTextSize = val
        );

        Option<Integer> hudTextSizeSlider = Option.<Integer>createBuilder()
                .name(Text.of("Text Size"))
                .description(OptionDescription.of(Text.of("Adjusts the size of text on the HUD.\nNote: Also scales padding.")))
                .stateManager(hudTextSizeState)
                .controller(opt -> IntegerSliderControllerBuilder.create(opt)
                        .range(5, 35)
                        .step(1)
                        .valueFormatter(val -> Text.literal(val + "px")))
                .build();

        return OptionGroup.createBuilder()
                .name(Text.of("HUD Misc."))
                .options(List.of(hudTextSizeSlider ))
                .build();
    };
}
