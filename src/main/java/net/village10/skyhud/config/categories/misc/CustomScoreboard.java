package net.village10.skyhud.config.categories.misc;

import com.google.gson.annotations.Expose;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorBoolean;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorButton;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorDraggableList;
import io.github.notenoughupdates.moulconfig.annotations.ConfigOption;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.village10.skyhud.config.Config;
import net.village10.skyhud.util.OverlayItem;
import net.village10.skyhud.util.ScoreboardData;
import net.village10.skyhud.util.TabData;
import net.village10.skyhud.util.hud.HudOverlay;
import net.village10.skyhud.util.hud.HudText;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class CustomScoreboard extends HudOverlay {

    public enum OverlayItem implements net.village10.skyhud.util.OverlayItem {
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

        OverlayItem(String displayName, Supplier<Text> value) {
            this.displayName = displayName;
            this.value = value;
        }

        @Override
        public Supplier<Text> getValue() {
            return value;
        }
    }

    public final String titleName = "SKYBLOCK";
    public Supplier<HudText> getElement = () -> Config.getConfig().hudElements.customScoreboard;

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
    @ConfigOption(name = "Title", desc = "Shows \"" + titleName + "\" on custom scoreboard.")
    @ConfigEditorBoolean
    public boolean title = true;

    @ConfigOption(name = "Add Blank", desc = "Click to add a blank to the custom scoreboard.")
    @ConfigEditorButton(buttonText = "Add")
    public transient Runnable addBlank = this::addBlank;

    @Expose
    @ConfigEditorDraggableList
    @ConfigOption(name="Order", desc = "Items on the custom scoreboard.")
    public List<OverlayItem> order = new ArrayList<>(Arrays.asList(
            OverlayItem.DATE,
            OverlayItem.BLANK,
            OverlayItem.SKYBLOCK_LEVEL,
            OverlayItem.SKYBLOCK_DATE,
            OverlayItem.TIME,
            OverlayItem.BLANK,
            OverlayItem.AREA,
            OverlayItem.LOCATION,
            OverlayItem.BLANK,
            OverlayItem.PURSE,
            OverlayItem.BANK,
            OverlayItem.SOULFLOW
    ));

    private void addBlank() {
        order.add(OverlayItem.BLANK);
    }
}
