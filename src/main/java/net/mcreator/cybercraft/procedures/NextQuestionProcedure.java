package net.mcreator.cybercraft.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.cybercraft.network.CybercraftModVariables;
import net.mcreator.cybercraft.CybercraftMod;

public class NextQuestionProcedure {
	public static void execute(LevelAccessor world) {
		CybercraftMod.LOGGER.info(CybercraftModVariables.MapVariables.get(world).questionNum);
		CybercraftMod.LOGGER.info(CybercraftModVariables.MapVariables.get(world).questionNum % 5);
		if (CybercraftModVariables.MapVariables.get(world).nextQuestion) {
			CybercraftModVariables.MapVariables.get(world).questionNum = CybercraftModVariables.MapVariables.get(world).questionNum + 1;
			CybercraftModVariables.MapVariables.get(world).syncData(world);
			CybercraftModVariables.MapVariables.get(world).nextQuestion = false;
			CybercraftModVariables.MapVariables.get(world).syncData(world);
			CybercraftModVariables.MapVariables.get(world).disableButton = false;
			CybercraftModVariables.MapVariables.get(world).syncData(world);
			ClearAnswerProcedure.execute(world);
			ChangeQuestionProcedure.execute(world);
		}
	}
}