package net.village10.skyhud.config.categories.misc;

import com.google.gson.annotations.Expose;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorBoolean;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorButton;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorDraggableList;
import io.github.notenoughupdates.moulconfig.annotations.ConfigOption;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.village10.skyhud.config.Config;
import net.village10.skyhud.hud.HudEditor;
import net.village10.skyhud.util.ScoreboardData;
import net.village10.skyhud.util.TabData;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class CustomScoreboard {
    public enum ScoreboardItem {
        BLANK("Blank", Text::empty),
        AREA("Area", () -> TabData.getSpecific("Area")),
        LOCATION("Location", () -> ScoreboardData.getSpecific("⏣")),
        TIME("Time", () -> ScoreboardData.getSpecific(List.of("☀", "☽"))),
        SKYBLOCK_DATE("Skyblock Date", () -> ScoreboardData.getSpecific(List.of("Summer", "Fall", "Winter", "Spring"))),
        DATE("Date", () -> ScoreboardData.getSpecific("/")),
        SOULFLOW("Soulflow", () -> TabData.getSpecific("Soulflow")),
        SKYBLOCK_LEVEL("Skyblock Level", () -> {
            List<Text> siblings = TabData.getSpecific("SB Level").getSiblings();
            MutableText result = Text.empty();
            siblings.stream()
                    .skip(2)
                    .forEachOrdered(result::append);
            return result;
        }),
        PURSE("Purse", () -> ScoreboardData.getSpecific("Purse:")),
        BANK("Bank", () -> TabData.getSpecific("Bank"));

        public final String displayName;
        public final Supplier<Text> value;

        ScoreboardItem(String displayName, Supplier<Text> value) {
            this.displayName = displayName;
            this.value = value;
        }
    }

    @Expose
    @ConfigOption(name = "Custom Scoreboard", desc = "A Hud element built to replace the in game scoreboard.")
    @ConfigEditorBoolean
    public boolean enabled = true;

    @Expose
    @ConfigOption(name = "Default Scoreboard", desc = "Toggles default scoreboard.")
    @ConfigEditorBoolean
    public boolean defaultEnabled = false;

    @Expose
    @ConfigOption(name = "Anchor Right", desc = "Forces custom scoreboard to right of screen.")
    @ConfigEditorBoolean
    public boolean anchorRight = true;

    @Expose
    @ConfigOption(name = "Title", desc = "Shows \"SKYBLOCK\" on custom scoreboard.")
    @ConfigEditorBoolean
    public boolean title = true;

    @ConfigOption(name = "Add Blank", desc = "Click to add a blank to the custom scoreboard.")
    @ConfigEditorButton(buttonText = "Add")
    public transient Runnable addBlank = this::addBlank;

    @Expose
    @ConfigEditorDraggableList
    @ConfigOption(name="Order", desc = "Items on the custom scoreboard.")
    public List<ScoreboardItem> order = new ArrayList<>(Arrays.asList(
            ScoreboardItem.DATE,
            ScoreboardItem.BLANK,
            ScoreboardItem.SKYBLOCK_LEVEL,
            ScoreboardItem.SKYBLOCK_DATE,
            ScoreboardItem.TIME,
            ScoreboardItem.BLANK,
            ScoreboardItem.AREA,
            ScoreboardItem.LOCATION,
            ScoreboardItem.BLANK,
            ScoreboardItem.PURSE,
            ScoreboardItem.BANK,
            ScoreboardItem.SOULFLOW
    ));

    private void addBlank() {
        order.add(ScoreboardItem.BLANK);
    }
}
