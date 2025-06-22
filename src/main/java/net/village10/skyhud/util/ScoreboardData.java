package net.village10.skyhud.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.*;

public class ScoreboardData {

    public static List<MutableText> scoreboardData = new ArrayList<>();

    public static void getScoreboardData() {
        ClientWorld world = MinecraftClient.getInstance().world;

        if (world != null) {
            scoreboardData = world.getScoreboard().getTeams().stream()
                    .filter(s -> s.getFormattedName().getString().contains("team_"))
                    .map(s -> s.getPrefix().copy().append(s.getSuffix())).toList();
        }
    }

    public static boolean inSkyblock() {
        ClientWorld world = MinecraftClient.getInstance().world;

        if (world != null) {
            return world.getScoreboard().getObjectives().stream().map(ScoreboardObjective::getName).toList().toString().contains("SBScoreboard");
        }
        return false;
    }

    public static Text getSpecific(String data) {
        if (scoreboardData != null) {
            List<MutableText> text = scoreboardData.stream().filter(s -> s.getString().contains(data)).toList();
            if (!text.isEmpty() && text.getFirst() != null) {
                return text.getFirst();
            }
        }
        return Text.literal("Error").formatted(Formatting.RED);
    }

    public static Text getSpecific(List<String> data) {
        if (scoreboardData != null) {
            List<MutableText> text = scoreboardData.stream().filter(s -> data.stream().anyMatch(s.getString()::contains)).toList();
            if (!text.isEmpty() && text.getFirst() != null) {
                return text.getFirst();
            }
        }
        return Text.literal("Error").formatted(Formatting.RED);
    }
}
