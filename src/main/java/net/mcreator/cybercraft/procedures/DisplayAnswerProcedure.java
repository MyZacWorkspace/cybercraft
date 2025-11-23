package net.mcreator.cybercraft.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.cybercraft.network.CybercraftModVariables;

public class DisplayAnswerProcedure {
	public static String execute(LevelAccessor world) {
		String updateAnswer = "";
		updateAnswer = CybercraftModVariables.MapVariables.get(world).displayAnswer;
		return updateAnswer;
	}
}