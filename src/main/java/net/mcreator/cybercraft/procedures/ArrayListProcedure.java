package net.mcreator.cybercraft.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.cybercraft.network.CybercraftModVariables;

import javax.annotation.Nullable;

import java.util.Arrays;
import java.util.ArrayList;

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
			CybercraftModVariables.MapVariables.get(world).questions.clear();
		}
		{
			CybercraftModVariables.MapVariables.get(world).answers.clear();
		}
		CybercraftModVariables.MapVariables.get(world).questions.addAll(new Object() {
			public ArrayList<Object> convert(String text, String separator) {
				return new ArrayList<>(Arrays.asList(text.split(separator)));
			}
		}.convert(CybercraftModVariables.MapVariables.get(world).allQuestions, ";"));
		CybercraftModVariables.MapVariables.get(world).syncData(world);
		CybercraftModVariables.MapVariables.get(world).answers.addAll(new Object() {
			public ArrayList<Object> convert(String text, String separator) {
				return new ArrayList<>(Arrays.asList(text.split(separator)));
			}
		}.convert(CybercraftModVariables.MapVariables.get(world).allAnswers, ";"));
		CybercraftModVariables.MapVariables.get(world).syncData(world);
	}
}