package dev.jimbob36047.client;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.minecraft.world.entity.player.Player;

import java.awt.*;

public class ScreenshotBackupClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {

		// this is the command, it does command stuff
		ClientCommandRegistrationCallback.EVENT.register((dispatcher, commandBuildContext) -> {
			dispatcher.register(ClientCommands.literal("screenshotbackup").executes(context -> {
				Player player = context.getSource().getPlayer();
				if (player != null) {
					// this runs the backing up part
					GetFilesCompress.run();
				}
				return Command.SINGLE_SUCCESS;
			}));
		});

	}
}