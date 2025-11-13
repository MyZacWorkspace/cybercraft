package net.mcreator.cybercraft.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.cybercraft.network.CybercraftModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class SetGlobalVariablesProcedure {
	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		execute(event, event.getEntity().level());
	}

	public static void execute(LevelAccessor world) {
		execute(null, world);
	}

	private static void execute(@Nullable Event event, LevelAccessor world) {
		CybercraftModVariables.MapVariables.get(world).questionNum = 1;
		CybercraftModVariables.MapVariables.get(world).syncData(world);
		CybercraftModVariables.MapVariables.get(world).question1 = "Hi";
		CybercraftModVariables.MapVariables.get(world).syncData(world);
		CybercraftModVariables.MapVariables.get(world).answer1 = "Phishing";
		CybercraftModVariables.MapVariables.get(world).syncData(world);
		CybercraftModVariables.MapVariables.get(world).question2 = "";
		CybercraftModVariables.MapVariables.get(world).syncData(world);
		CybercraftModVariables.MapVariables.get(world).answer2 = "";
		CybercraftModVariables.MapVariables.get(world).syncData(world);
	}
}