package net.village10.skyhud.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import net.village10.skyhud.mixin.PlayerListAccessor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TabData {

    public static List<Text> tabData = new ArrayList<Text>();
    public static String area = "";

    public static void getTabData() {
        ClientPlayNetworkHandler networkHandler = MinecraftClient.getInstance().getNetworkHandler();

        if (networkHandler != null) {
            List<PlayerListEntry> playerList = networkHandler.getPlayerList()
                    .stream()
                    .sorted(PlayerListAccessor.getOrdering())
                    .toList();
            tabData = playerList.stream()
                    .map(PlayerListEntry::getDisplayName)
                    .filter(Objects::nonNull)
                    .map(text -> text.getString().isBlank() ? null : text)
                    .filter(Objects::nonNull)
                    .toList();
            area = getSpecific("Area").getString().replace("Area: ", "");
        }
    }

    public static Text getSpecific(String data) {
        return getSpecificWithException(data, "Enable " + data + " in /tablist");
    }

    public static Text getSpecificWithException(String data, String exception) {
        return tabData
                .stream()
                .filter(text -> text.getString().contains(data))
                .findFirst()
                .orElse( exception != null ? Text.literal(exception).withColor(0xfffb00) : null);
    }
}
