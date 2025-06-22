package net.village10.skyhud.util;

import net.minecraft.text.Text;

import java.util.function.Supplier;

public interface OverlayItem<T> {
    Supplier<Text> getValue();
}
