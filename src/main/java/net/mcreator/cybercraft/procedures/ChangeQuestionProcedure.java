package net.mcreator.cybercraft.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.cybercraft.network.CybercraftModVariables;

public class ChangeQuestionProcedure {
	public static void execute(LevelAccessor world) {
		CybercraftModVariables.MapVariables.get(world).displayQuestion = CybercraftModVariables.MapVariables.get(world).questions.get((int) (CybercraftModVariables.MapVariables.get(world).questionNum - 1)) instanceof String _str0 ? _str0 : "";
		CybercraftModVariables.MapVariables.get(world).syncData(world);
	}
}