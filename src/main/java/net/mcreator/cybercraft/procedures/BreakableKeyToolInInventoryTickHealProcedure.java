package net.mcreator.cybercraft.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.server.level.ServerLevel;

public class BreakableKeyToolInInventoryTickHealProcedure {
	public static void execute(LevelAccessor world, ItemStack itemstack) {
		if (world.dayTime() % 300 == 0 && world.dayTime() != 0) {
			if (world instanceof ServerLevel _level) {
				itemstack.hurtAndBreak(25, _level, null, _stkprov -> {
				});
			}
		}
	}
}