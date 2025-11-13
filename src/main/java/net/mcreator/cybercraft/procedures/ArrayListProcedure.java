package net.mcreator.cybercraft.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.cybercraft.network.CybercraftModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class ArrayListProcedure {
	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		execute(event, event.getEntity().level());
	}

	public static void execute(LevelAccessor world) {
		execute(null, world);
	}

	private static void execute(@Nullable Event event, LevelAccessor world) {
		{
			CybercraftModVariables.MapVariables.get(world).allQuestions.clear();
		}
		{
			CybercraftModVariables.MapVariables.get(world).allAnswers.clear();
		}
		{
			CybercraftModVariables.MapVariables.get(world).allQuestions.add(CybercraftModVariables.MapVariables.get(world).question1);
		}
		{
			CybercraftModVariables.MapVariables.get(world).allAnswers.add(CybercraftModVariables.MapVariables.get(world).answer1);
		}
		{
			CybercraftModVariables.MapVariables.get(world).allQuestions.add(CybercraftModVariables.MapVariables.get(world).question2);
		}
		{
			CybercraftModVariables.MapVariables.get(world).allAnswers.add(CybercraftModVariables.MapVariables.get(world).answer2);
		}
	}
}