package net.mcreator.cybercraft.item;

public class SymmetricEncryptionKeyItem extends Item {
	public SymmetricEncryptionKeyItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).stacksTo(1));
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public boolean isFoil(ItemStack itemstack) {
		return true;
	}
}