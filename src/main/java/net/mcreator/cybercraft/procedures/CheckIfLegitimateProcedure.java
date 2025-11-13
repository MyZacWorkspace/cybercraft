package net.mcreator.cybercraft.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.cybercraft.network.CybercraftModVariables;

public class CheckIfLegitimateProcedure {
	public static void execute(LevelAccessor world) {
		String currentAnswer = "";
		currentAnswer = CybercraftModVariables.MapVariables.get(world).allAnswers.get((int) (CybercraftModVariables.MapVariables.get(world).questionNum - 1)) instanceof String _str0 ? _str0 : "";
		if (currentAnswer.contains("Legitimate")) {
			CybercraftModVariables.MapVariables.get(world).displayAnswer = "Correct";
			CybercraftModVariables.MapVariables.get(world).syncData(world);
		} else {
			CybercraftModVariables.MapVariables.get(world).displayAnswer = "Incorrect";
			CybercraftModVariables.MapVariables.get(world).syncData(world);
		}
	}
}