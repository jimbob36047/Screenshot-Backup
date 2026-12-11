package dev.jimbob36047;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ScreenshotBackup implements ModInitializer {
	// logger stuff, probably important
	public static final String MOD_ID = "screenshot-backup";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Loaded Screenshot Backup");
	}

	//idk what this does, imma leave it
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
