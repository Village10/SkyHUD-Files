package net.village10.skyhud.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import net.village10.skyhud.mixin.PlayerListMixin;

import java.util.List;

public class TabData {

    private static List<String> getTabData() {
        List<String> tabDataList = new java.util.ArrayList<>(List.of());
        Boolean isInfo = false;
        PlayerListHud hud = MinecraftClient.getInstance().inGameHud.getPlayerListHud();
        List<PlayerListEntry> entries = ((PlayerListMixin) hud).callCollectPlayerEntries();

        for (PlayerListEntry entry : entries) {
            Text displayName = entry.getDisplayName();
            if (displayName != null && displayName.contains(Text.of("Info"))) {
                isInfo = true;
            } else if (isInfo) {
                tabDataList.add(displayName.toString());
            }
        }
        return tabDataList;
    }

    public static String getArea() {
        for (String string : getTabData()) {
            if (string.contains("Area: ")) {
                return string.replace("Area: ", "");
            }
        }
        return "Loading...";
    }
}
