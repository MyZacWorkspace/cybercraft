package net.mcreator.cybercraft.procedures;

import net.neoforged.bus.api.Event;

@EventBusSubscriber
public class SetGlobalVariablesProcedure {
	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		execute(event);
	}

	public static void execute() {
		execute(null);
	}

	private static void execute(@Nullable Event event) {
	}
}