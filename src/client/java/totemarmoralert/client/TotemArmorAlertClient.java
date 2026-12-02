package totemarmoralert.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.resources.Identifier;

public class TotemArmorAlertClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClientTickEvents.END_CLIENT_TICK.register(AlertScanner::tick);
		HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("totem--armor-alert", "alerts"),
				AlertHudRenderer::render);
	}
}