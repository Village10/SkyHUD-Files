package net.village10.skyhud.config.general.groups;

import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.api.StateManager;
import dev.isxander.yacl3.api.controller.FloatSliderControllerBuilder;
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

        StateManager<Integer> hudSpacingState = StateManager.createSimple(
                2,
                () -> Config.INSTANCE.hudSpacing,
                val -> Config.INSTANCE.hudSpacing = val
        );

        Option<Integer> hudTextSizeSlider = Option.<Integer>createBuilder()
                .name(Text.of("Text Size"))
                .description(OptionDescription.of(Text.of("The size of text on the HUD.\nNote: Also scales padding.")))
                .stateManager(hudTextSizeState)
                .controller(opt -> IntegerSliderControllerBuilder.create(opt)
                        .range(5, 35)
                        .step(1)
                        .valueFormatter(val -> Text.literal(val + "px")))
                .build();

        Option<Integer> hudSpacingSlider = Option.<Integer>createBuilder()
                .name(Text.of("Spacing"))
                .description(OptionDescription.of(Text.of("The distance between lines of text on HUD components.")))
                .stateManager(hudSpacingState)
                .controller(opt -> IntegerSliderControllerBuilder.create(opt)
                        .range(0, 8)
                        .step(1)
                        .valueFormatter(val -> Text.literal(val + "px")))
                .build();

        return OptionGroup.createBuilder()
                .name(Text.of("HUD Misc."))
                .options(List.of(hudTextSizeSlider, hudSpacingSlider))
                .build();
    };
}
