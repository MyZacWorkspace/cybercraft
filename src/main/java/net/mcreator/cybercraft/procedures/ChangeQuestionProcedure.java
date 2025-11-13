package net.mcreator.cybercraft.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.cybercraft.network.CybercraftModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class ChangeQuestionProcedure {
	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		execute(event, event.getEntity().level());
	}

	public static void execute(LevelAccessor world) {
		execute(null, world);
	}

	private static void execute(@Nullable Event event, LevelAccessor world) {
		CybercraftModVariables.MapVariables.get(world).displayQuestion = CybercraftModVariables.MapVariables.get(world).allQuestions.get((int) (CybercraftModVariables.MapVariables.get(world).questionNum - 1)) instanceof String _str0 ? _str0 : "";
		CybercraftModVariables.MapVariables.get(world).syncData(world);
	}
}