package net.mcreator.cybercraft.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.cybercraft.network.CybercraftModVariables;

public class ClearAnswerProcedure {
	public static void execute(LevelAccessor world) {
		CybercraftModVariables.MapVariables.get(world).displayAnswer = "";
		CybercraftModVariables.MapVariables.get(world).syncData(world);
	}
}