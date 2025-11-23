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
		CybercraftModVariables.MapVariables.get(world).nextQuestion = false;
		CybercraftModVariables.MapVariables.get(world).syncData(world);
		CybercraftModVariables.MapVariables.get(world).disableButton = false;
		CybercraftModVariables.MapVariables.get(world).syncData(world);
		CybercraftModVariables.MapVariables.get(
				world).allQuestions = "Question 1;Question 2;Question 3;Question 4;Question 5;Question 6;Question 7;Question 8;Question 9;Question 10;Question 11;Question 12;Question 13;Question 14;Question 15;Question 16;Question 17;Question 18;Question 19;Question 20;Question 21;Question 22;Question 23;Question 24;Question 25;Question 26;Question 27;Question 28;Question 29;Question 30;Question 31;Question 32;Question 33;Question 34;Question 35;Question 36;Question 37;Question 38;Question 39;Question 40;Question 41;Question 42;Question 43;Question 44;Question 45;Question 46;Question 47;Question 48;Question 49;Question 50";
		CybercraftModVariables.MapVariables.get(world).syncData(world);
		CybercraftModVariables.MapVariables.get(
				world).allAnswers = "Answer 1;Answer 2;Answer 3;Answer 4;Answer 5;Answer 6;Answer 7;Answer 8;Answer 9;Answer 10;Answer 11;Answer 12;Answer 13;Answer 14;Answer 15;Answer 16;Answer 17;Answer 18;Answer 19;Answer 20;Answer 21;Answer 22;Answer 23;Answer 24;Answer 25;Answer 26;Answer 27;Answer 28;Answer 29;Answer 30;Answer 31;Answer 32;Answer 33;Answer 34;Answer 35;Answer 36;Answer 37;Answer 38;Answer 39;Answer 40;Answer 41;Answer 42;Answer 43;Answer 44;Answer 45;Answer 46;Answer 47;Answer 48;Answer 49;Answer 50";
		CybercraftModVariables.MapVariables.get(world).syncData(world);
	}
}