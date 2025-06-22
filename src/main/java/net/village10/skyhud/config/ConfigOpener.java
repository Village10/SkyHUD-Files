package net.village10.skyhud.config;

import io.github.notenoughupdates.moulconfig.gui.GuiElementWrapper;
import net.minecraft.client.MinecraftClient;
import net.village10.skyhud.hud.HudEditor;

public class ConfigOpener {

    public static boolean openConfig = false;
    public static String search;
    public static String category;
    public static Boolean openHudEditor = false;

    public static void tick() {
        if (openConfig) {
            openConfig = false;
            var editor = Config.getManagedConfig().getEditor();
            if (search != null) {
                editor.search(search);
                search = null;
            }
            if (category != null) {
                editor.getAllCategories().values().stream()
                        .filter(cat -> cat.getIdentifier().toLowerCase().contains(category.toLowerCase()))
                        .findFirst().ifPresent(editor::setSelectedCategory);
                category = null;
            }
            MinecraftClient.getInstance().setScreen(new GuiElementWrapper(editor));
        } else if (openHudEditor) {
            openHudEditor = false;
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc != null) {
                mc.setScreen(new HudEditor(Config.getConfig().hudElements.getHudElements()));
            }
        }
    }
}
