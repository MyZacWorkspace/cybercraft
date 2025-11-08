/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.cybercraft.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.Item;

import net.mcreator.cybercraft.item.SymmetricEncryptionKeyItem;
import net.mcreator.cybercraft.item.SmartphoneItem;
import net.mcreator.cybercraft.CybercraftMod;

import java.util.function.Function;

public class CybercraftModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(CybercraftMod.MODID);
	public static final DeferredItem<Item> SMARTPHONE = register("smartphone", SmartphoneItem::new);
	public static final DeferredItem<Item> HACKER_SPAWN_EGG = register("hacker_spawn_egg", properties -> new SpawnEggItem(CybercraftModEntities.HACKER.get(), properties));
	public static final DeferredItem<Item> SYMMETRIC_ENCRYPTION_KEY = register("symmetric_encryption_key", SymmetricEncryptionKeyItem::new);

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, new Item.Properties());
	}
}