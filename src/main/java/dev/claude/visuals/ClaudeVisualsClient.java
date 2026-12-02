package dev.claude.visuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class ClaudeVisualsClient implements ClientModInitializer {
	public static KeyBinding MENU_KEY;
	public static KeyBinding ZOOM_KEY;

	@Override
	public void onInitializeClient() {
		Config.load();

		KeyBinding.Category category = KeyBinding.Category.create(Identifier.of("claudevisuals", "main"));
		MENU_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.claudevisuals.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, category));
		ZOOM_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.claudevisuals.zoom", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C, category));

		ClientTickEvents.END_CLIENT_TICK.register(ClaudeVisualsClient::tick);
		HudRenderCallback.EVENT.register(Hud::render);
	}

	private static void tick(MinecraftClient client) {
		while (MENU_KEY.wasPressed()) {
			client.setScreen(new ModuleScreen());
		}
		Modules.tick(client);
	}
}
