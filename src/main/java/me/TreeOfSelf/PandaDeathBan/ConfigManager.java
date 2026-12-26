package me.TreeOfSelf.PandaDeathBan;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class ConfigManager {
    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .disableHtmlEscaping()
            .create();
    private static final File CONFIG_FILE = new File("config/PandaDeathBan.json");

    private static Config config;

    public static class Config {
        public long banDurationSeconds = 604800;
        public int disconnectTimerSeconds = 5;
        public List<String> banMessage = Arrays.asList(
                "<red>☠ You are Dead ☠</red>",
                "",
                "<white>You can join in: <yellow>%death_time_remaining%</yellow></white>",
                "",
                "<gray>Discord: discord.hardcoreanarchy.gay</gray>"
        );
        // First death with less playtime than this gets one of the shorter bans below, 0 = off
        public long newPlayerPlaytimeSeconds = 0;
        // 0 = no ban, they respawn right away and get newPlayerNoBanMessage in chat
        public long newPlayerPvpBanSeconds = 900;
        public long newPlayerBanSeconds = 3600;
        public List<String> newPlayerPvpBanMessage = Arrays.asList(
                "<red>☠ Looks like you got spawn killed ☠</red>",
                "",
                "<white>You can join in: <yellow>%death_time_remaining%</yellow></white>",
                "",
                "<white>Be careful who you trust, and don't share your coords.</white>",
                "<gray>First deaths get a short ban. The next one is %full_ban_time%.</gray>"
        );
        public List<String> newPlayerNoBanMessage = Arrays.asList(
                "<red><bold>You were killed by another player. Do not trust anyone, and don't share your coords!",
                "<yellow>You were not banned because it was your first death. The next death bans you for %full_ban_time%."
        );
        public List<String> newPlayerBanMessage = Arrays.asList(
                "<red>☠ You are Dead ☠</red>",
                "",
                "<white>You can join in: <yellow>%death_time_remaining%</yellow></white>",
                "",
                "<white>Be careful out there.</white>",
                "<gray>First deaths get a short ban. The next one is %full_ban_time%.</gray>"
        );
    }

    public static void loadConfig() {
        try {
            File configDir = new File("config");
            if (!configDir.exists()) {
                configDir.mkdirs();
            }

            if (!CONFIG_FILE.exists()) {
                config = new Config();
                saveConfig();
                PandaDeathBan.LOGGER.info("Created default config file");
                return;
            }

            try (FileReader reader = new FileReader(CONFIG_FILE)) {
                config = GSON.fromJson(reader, Config.class);

                if (config == null) {
                    config = new Config();
                }
                if (config.banMessage == null) {
                    config.banMessage = new Config().banMessage;
                }
                if (config.newPlayerPvpBanMessage == null) {
                    config.newPlayerPvpBanMessage = new Config().newPlayerPvpBanMessage;
                }
                if (config.newPlayerNoBanMessage == null) {
                    config.newPlayerNoBanMessage = new Config().newPlayerNoBanMessage;
                }
                if (config.newPlayerBanMessage == null) {
                    config.newPlayerBanMessage = new Config().newPlayerBanMessage;
                }

                saveConfig();
                PandaDeathBan.LOGGER.info("Loaded config file");
            }
        } catch (IOException e) {
            PandaDeathBan.LOGGER.error("Failed to load config, using defaults", e);
            config = new Config();
        }
    }

    private static void saveConfig() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(config, writer);
        } catch (IOException e) {
            PandaDeathBan.LOGGER.error("Failed to save config", e);
        }
    }

    public static Config getConfig() {
        if (config == null) {
            loadConfig();
        }
        return config;
    }
}