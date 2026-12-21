package com.serilum.biomespawnpoint.forge.events;

import com.mojang.logging.LogUtils;
import com.serilum.biomespawnpoint.cmds.CommandBiomeSpawnPoint;
import com.serilum.biomespawnpoint.events.BiomeSpawnEvent;
import com.natamus.collective.functions.WorldFunctions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ServerLevelData;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import org.slf4j.Logger;

public class ForgeBiomeSpawnEvent {
	public static void registerEventsInBus() {
		// BusGroup.DEFAULT.register(MethodHandles.lookup(), ForgeBiomeSpawnEvent.class);

		LevelEvent.CreateSpawnPosition.BUS.addListener(ForgeBiomeSpawnEvent::onWorldLoad);
		RegisterCommandsEvent.BUS.addListener(ForgeBiomeSpawnEvent::registerCommands);
		ServerStartedEvent.BUS.addListener(ForgeBiomeSpawnEvent::onServerStarted);
		EntityJoinLevelEvent.BUS.addListener(ForgeBiomeSpawnEvent::onEntityJoin);
	}

	public static void registerCommands(RegisterCommandsEvent e) {
		CommandBiomeSpawnPoint.register(e.getDispatcher());
	}

	private static final Logger logger = LogUtils.getLogger();

	@SubscribeEvent
	public static boolean onWorldLoad(LevelEvent.CreateSpawnPosition e) {
		Level level = WorldFunctions.getWorldIfInstanceOfAndNotRemote(e.getLevel());
		if (level == null) {
			return false;
		}

		if (BiomeSpawnEvent.onWorldLoad((ServerLevel)level, (ServerLevelData)level.getLevelData())) {
			return true;
		}
		return false;
	}

	public static void onServerStarted(ServerStartedEvent e) {
		BiomeSpawnEvent.onServerStarted(e.getServer());
	}

	public static void onEntityJoin(EntityJoinLevelEvent e) {
		BiomeSpawnEvent.onEntityJoin(e.getLevel(), e.getEntity());
	}
}
