package net.village10.skyhud;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.api.ClientModInitializer;

import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.village10.skyhud.config.Config;
import net.village10.skyhud.config.ConfigScreen;
import net.village10.skyhud.config.ConfigOpener;
import net.village10.skyhud.hud.HudRenderer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.File;

import static net.village10.skyhud.config.ConfigOpener.openConfigNextTick;

public class SkyHUD implements ClientModInitializer {
	public static final String MOD_ID = "skyhud";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		MinecraftClient client = MinecraftClient.getInstance();


		File configDir = new File(FabricLoader.getInstance().getConfigDir().toFile(), "skyhud");
		if (!configDir.exists()) configDir.mkdirs();
		Config.init(configDir);

		ConfigOpener.init();
		ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
			dispatcher.register(ClientCommandManager.literal("skyhud")
					.executes(context -> {
						ConfigOpener.openConfigNextTick = true;
						return 1;
					})
					.then(ClientCommandManager.literal("disable")
							.executes(context -> {
								Config.INSTANCE.hud = false;
								client.player.sendMessage(Text.of("SkyHUD Disabled"), false);
								return 1;
							})
					)
					.then(ClientCommandManager.literal("enable")
							.executes(context -> {
								Config.INSTANCE.hud = true;
								client.player.sendMessage(Text.of("SkyHUD Enabled"), false);
								return 1;
							})
					)
			);
		});

		HudRenderCallback.EVENT.register(new HudRenderer());
	}

	private void registerClientCommands(CommandDispatcher<FabricClientCommandSource> dispatcher) {
		dispatcher.register(ClientCommandManager.literal("skyhud")
				.executes(context -> {
					ClientTickEvents.END_CLIENT_TICK.register(client -> {
						if (openConfigNextTick) {
							openConfigNextTick = false;
							client.setScreen(ConfigScreen.create(client.currentScreen));
						}
					});

					return 1;
				})
		);
	}
}