package net.village10.skyhud.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.village10.skyhud.config.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(InGameHud.class)
public class ScoreboardHider {
    @Inject(method = "renderScoreboardSidebar", at = @At("HEAD"), cancellable = true)
    private void hideScoreboard(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (!Config.getConfig().misc.customScoreboard.defaultEnabled) {
            ci.cancel();
        }
    }
}
