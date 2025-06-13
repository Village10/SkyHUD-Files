package net.village10.skyhud.util;

import dev.isxander.yacl3.api.LabelOption;
import dev.isxander.yacl3.api.Option;
import net.minecraft.text.Text;

import java.util.List;

public class Labels {
    public static List<Option<Text>> Label(String label) {
        return List.of(
                LabelOption.create(Text.of(label))
        );
    };
}
