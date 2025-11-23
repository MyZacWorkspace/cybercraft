package net.mcreator.cybercraft.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.cybercraft.network.CybercraftModVariables;

public class DisplayQuestionProcedure {
	public static String execute(LevelAccessor world) {
		String updateQuestion = "";
		updateQuestion = CybercraftModVariables.MapVariables.get(world).displayQuestion;
		return updateQuestion;
	}
}