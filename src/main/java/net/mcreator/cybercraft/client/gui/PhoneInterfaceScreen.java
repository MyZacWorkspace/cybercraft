package net.mcreator.cybercraft.client.gui;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.cybercraft.world.inventory.PhoneInterfaceMenu;
import net.mcreator.cybercraft.procedures.DisplayTimeProcedure;
import net.mcreator.cybercraft.procedures.DisplayQuestionProcedure;
import net.mcreator.cybercraft.procedures.DisplayAnswerProcedure;
import net.mcreator.cybercraft.network.PhoneInterfaceButtonMessage;
import net.mcreator.cybercraft.init.CybercraftModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class PhoneInterfaceScreen extends AbstractContainerScreen<PhoneInterfaceMenu> implements CybercraftModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_legitimate;
	Button button_phishing;
	Button button_next;

	public PhoneInterfaceScreen(PhoneInterfaceMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 160;
		this.imageHeight = 215;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("cybercraft:textures/screens/phone_interface.png");

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(RenderType::guiTextured, texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(key, b, c);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, DisplayQuestionProcedure.execute(world), 16, 31, -12829636, false);
		guiGraphics.drawString(this.font, DisplayAnswerProcedure.execute(world), 43, 94, -12829636, false);
		guiGraphics.drawString(this.font, DisplayTimeProcedure.execute(world), 52, 13, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_legitimate = Button.builder(Component.translatable("gui.cybercraft.phone_interface.button_legitimate"), e -> {
			int x = PhoneInterfaceScreen.this.x;
			int y = PhoneInterfaceScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new PhoneInterfaceButtonMessage(0, x, y, z));
				PhoneInterfaceButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 40, this.topPos + 118, 77, 20).build();
		this.addRenderableWidget(button_legitimate);
		button_phishing = Button.builder(Component.translatable("gui.cybercraft.phone_interface.button_phishing"), e -> {
			int x = PhoneInterfaceScreen.this.x;
			int y = PhoneInterfaceScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new PhoneInterfaceButtonMessage(1, x, y, z));
				PhoneInterfaceButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 45, this.topPos + 147, 67, 20).build();
		this.addRenderableWidget(button_phishing);
		button_next = Button.builder(Component.translatable("gui.cybercraft.phone_interface.button_next"), e -> {
			int x = PhoneInterfaceScreen.this.x;
			int y = PhoneInterfaceScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new PhoneInterfaceButtonMessage(2, x, y, z));
				PhoneInterfaceButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 56, this.topPos + 175, 46, 20).build();
		this.addRenderableWidget(button_next);
	}
}