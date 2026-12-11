package dev.jimbob36047.client;

import dev.jimbob36047.ScreenshotBackup;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class GetFilesCompress {

    public static void run(Player player) {

        // this formats the date and time that looks nice
        LocalDateTime date = LocalDateTime.now();
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy_HH-mm-ss");
        String formattedDate = date.format(myFormatObj);

        // directory stuff, idk
        Path gameDirec = FabricLoader.getInstance().getGameDir();
        Path ssDir = gameDirec.resolve("screenshots");
        Path outDir = gameDirec.resolve("screenshot-backup");
        Path zipPath = outDir.resolve("backup_" + formattedDate + ".zip");
        String fileName = "backup_" + formattedDate + ".zip";

        // this saves the zip
        try {
            Files.createDirectories(outDir);

            try (OutputStream out = Files.newOutputStream(zipPath);
                 ZipOutputStream zipOut = new ZipOutputStream(out);
                 var stream = Files.walk(ssDir)) {

                for (Path file : stream.filter(Files::isRegularFile).toList()) {
                    String entryName = ssDir.relativize(file)
                            .toString()
                            .replace('\\', '/');

                    zipOut.putNextEntry(new ZipEntry(entryName));
                    try (InputStream in = Files.newInputStream(file)) {
                        in.transferTo(zipOut);
                    }
                    zipOut.closeEntry();
                }
                // log of backup file location
                ScreenshotBackup.LOGGER.info("Saved zip backup to " + zipPath);
                // sends clickable message in chat
                player.sendSystemMessage(Component.literal("Saved zip to " + fileName)
                        .withStyle(ChatFormatting.UNDERLINE)
                        .withStyle(s -> s.withClickEvent(new ClickEvent.OpenFile(outDir.toFile().getAbsolutePath()))));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
