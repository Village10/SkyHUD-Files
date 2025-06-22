package net.village10.skyhud;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ClientModInitializer;

import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.village10.skyhud.config.Config;
import net.village10.skyhud.config.ConfigOpener;
import net.village10.skyhud.hud.HudEditor;
import net.village10.skyhud.hud.HudRenderer;
import net.village10.skyhud.util.ScoreboardData;
import net.village10.skyhud.util.TabData;
import net.village10.skyhud.util.TickHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.argument;

public class SkyHUD implements ClientModInitializer {
	public static final String MOD_ID = "skyhud";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		MinecraftClient client = MinecraftClient.getInstance();

        Config.init();
		TickHandler.init();

		ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
			dispatcher.register(ClientCommandManager.literal("skyhud")
					.executes(context -> {
						ScoreboardData.getScoreboardData();
						ConfigOpener.openConfig = true;
						return 1;
					})
					.then(ClientCommandManager.literal("disable")
							.executes(context -> {
								Config.getConfig().general.hudCustomization.hud = false;
								client.player.sendMessage(Text.of("SkyHUD Disabled"), false);
								return 1;
							})
					)
					.then(ClientCommandManager.literal("enable")
							.executes(context -> {
								Config.getConfig().general.hudCustomization.hud = true;
								client.player.sendMessage(Text.of("SkyHUD Enabled"), false);
								return 1;
							})
					)
					.then(ClientCommandManager.literal("hud")
							.executes(context -> {
								ConfigOpener.openHudEditor = true;
								return 1;
							})
					)
					.then(ClientCommandManager.literal("help")
							.executes(context -> {
								ConfigOpener.category = "help";
								ConfigOpener.openConfig = true;
								return 1;
							})
					)
					.then(ClientCommandManager.literal("search")
							.then(argument("query", StringArgumentType.greedyString())
									.executes(context -> {
										ConfigOpener.openConfig = true;
										ConfigOpener.search = StringArgumentType.getString(context, "query");
										return 1;
									})
							)
					)
			);
		});

		HudRenderCallback.EVENT.register(new HudRenderer());
	}
}