package net.mcreator.cybercraft.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.core.BlockPos;

import net.mcreator.cybercraft.procedures.NextQuestionProcedure;
import net.mcreator.cybercraft.procedures.CheckIfPhishingProcedure;
import net.mcreator.cybercraft.procedures.CheckIfLegitimateProcedure;
import net.mcreator.cybercraft.CybercraftMod;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public record PhoneInterfaceButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {

	public static final Type<PhoneInterfaceButtonMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(CybercraftMod.MODID, "phone_interface_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, PhoneInterfaceButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, PhoneInterfaceButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new PhoneInterfaceButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));
	@Override
	public Type<PhoneInterfaceButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final PhoneInterfaceButtonMessage message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.SERVERBOUND) {
			context.enqueueWork(() -> handleButtonAction(context.player(), message.buttonID, message.x, message.y, message.z)).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		Level world = entity.level();
		// security measure to prevent arbitrary chunk generation
		if (!world.hasChunkAt(new BlockPos(x, y, z)))
			return;
		if (buttonID == 0) {

			CheckIfLegitimateProcedure.execute(world);
		}
		if (buttonID == 1) {

			CheckIfPhishingProcedure.execute(world);
		}
		if (buttonID == 2) {

			NextQuestionProcedure.execute(world);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		CybercraftMod.addNetworkMessage(PhoneInterfaceButtonMessage.TYPE, PhoneInterfaceButtonMessage.STREAM_CODEC, PhoneInterfaceButtonMessage::handleData);
	}
}