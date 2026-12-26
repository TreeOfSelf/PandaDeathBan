package me.TreeOfSelf.PandaDeathBan;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class PandaDeathBan implements ModInitializer {

	public static final Logger LOGGER = LoggerFactory.getLogger("panda-death-ban");
	public static final String MOD_ID = "panda-death-ban";

	@Override
	public void onInitialize() {
		LOGGER.info("PandaDeathBan Started!");

		ConfigManager.loadConfig();

		CommandRegistrationCallback.EVENT.register((dispatcher, dedicated, environment) -> {
			DeathBanResetCommand.register(dispatcher);
		});

		ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
			StateSaverAndLoader.PlayerDeathBanData playerData = StateSaverAndLoader.getPlayerState(newPlayer);
			if (!alive && playerData.banType == BanType.NEW_PLAYER_PVP && playerData.deathUnbanTime == 0L) {
				MinecraftServer server = newPlayer.level().getServer();
				playerData.banType = BanType.NORMAL;
				StateSaverAndLoader.getServerState(server).setDirty();
				newPlayer.sendSystemMessage(BanMessageUtil.createNoBanMessage(server));
			}
		});

		ServerTickEvents.END_SERVER_TICK.register(server -> {
			long currentTick = server.getTickCount();
			List<ServerPlayer> playersToDisconnect = new ArrayList<>();

			for (ServerPlayer player : server.getPlayerList().getPlayers()) {
				StateSaverAndLoader.PlayerDeathBanData playerData = StateSaverAndLoader.getPlayerState(player);
				if (playerData.disconnectAtTick != -1 && currentTick >= playerData.disconnectAtTick) {
					playersToDisconnect.add(player);
				}
			}

			for (ServerPlayer player : playersToDisconnect) {
				StateSaverAndLoader.PlayerDeathBanData playerData = StateSaverAndLoader.getPlayerState(player);
				long currentTimeMillis = System.currentTimeMillis();
				playerData.deathUnbanTime = (currentTimeMillis / 1000L) + playerData.banType.seconds();
				playerData.disconnectAtTick = -1;
				StateSaverAndLoader.getServerState(server).setDirty();

				if (player.connection != null) {
					player.connection.disconnect(BanMessageUtil.createBanMessage(server, playerData));
				}
			}
		});
	}
}
