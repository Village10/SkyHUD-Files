package net.village10.skyhud.util.hud;

import net.minecraft.text.Text;
import net.village10.skyhud.util.OverlayItem;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public abstract class HudOverlay {
    public static List<HudOverlay> overlays = new ArrayList<>(

    );

    public HudOverlay() {
        overlays.add(this);
    }

    public boolean getEnabled() {
        return getFieldValue("enabled",false);
    }

    public boolean getTitle() {
        return getFieldValue("title", false);
    }

    public String getTitleName() {
        return getFieldValue("titleName", "Error");
    }

    public boolean getAnchorRight() {
        return getFieldValue("anchorRight", false);
    }

    public List<? extends OverlayItem<Text>> getOrder() {
        return getFieldValue("order", new ArrayList<>());
    }

    public Supplier<HudText> getElement() {
        return getFieldValue("getElement", () -> null);
    }

    public String getArea() {
        return getFieldValue("area", "Any");
    }

    public void setEnabled(Boolean enabled) {
        setFieldValue("enabled", enabled);
    }

    @SuppressWarnings("unchecked")
    private <T> T getFieldValue(String fieldName, T defaultValue) {
        try {
            Field field = this.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            Object value = field.get(this);
            return value != null ? (T) value : defaultValue;
        } catch (NoSuchFieldException | IllegalAccessException e) {
            return defaultValue;
        }
    }

    private <T> void setFieldValue(String fieldName, T value) {
        try {
            Field field = this.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(this, value);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }
}
