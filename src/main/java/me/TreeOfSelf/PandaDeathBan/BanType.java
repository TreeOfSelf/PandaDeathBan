package me.TreeOfSelf.PandaDeathBan;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public enum BanType {
    NORMAL,
    NEW_PLAYER,
    NEW_PLAYER_PVP;

    // Called before vanilla counts the death, so a first death still has 0 deaths
    public static BanType of(ServerPlayer player, DamageSource source) {
        long playtimeSeconds = player.getStats().getValue(Stats.CUSTOM.get(Stats.PLAY_TIME)) / 20L;
        int deaths = player.getStats().getValue(Stats.CUSTOM.get(Stats.DEATHS));
        if (deaths > 0 || playtimeSeconds >= ConfigManager.getConfig().newPlayerPlaytimeSeconds) {
            return NORMAL;
        }
        // The kill credit also covers someone hit by a player who then falls or burns to death
        return isOtherPlayer(player, source.getEntity()) || isOtherPlayer(player, player.getKillCredit()) ? NEW_PLAYER_PVP : NEW_PLAYER;
    }

    private static boolean isOtherPlayer(ServerPlayer player, Entity killer) {
        return killer instanceof Player && killer != player;
    }

    public static BanType byName(String name) {
        for (BanType type : values()) {
            if (type.name().equals(name)) {
                return type;
            }
        }
        return NORMAL;
    }

    public long seconds() {
        ConfigManager.Config config = ConfigManager.getConfig();
        return switch (this) {
            case NORMAL -> config.banDurationSeconds;
            case NEW_PLAYER -> config.newPlayerBanSeconds;
            case NEW_PLAYER_PVP -> config.newPlayerPvpBanSeconds;
        };
    }

    public List<String> message() {
        ConfigManager.Config config = ConfigManager.getConfig();
        return switch (this) {
            case NORMAL -> config.banMessage;
            case NEW_PLAYER -> config.newPlayerBanMessage;
            case NEW_PLAYER_PVP -> config.newPlayerPvpBanMessage;
        };
    }
}
