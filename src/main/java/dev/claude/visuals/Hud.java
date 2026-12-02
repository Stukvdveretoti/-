package dev.claude.visuals;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public final class Hud {
	private Hud() {
	}

	public static void render(DrawContext context, RenderTickCounter tickCounter) {
		if (!Modules.HUD.enabled) {
			return;
		}
		MinecraftClient client = MinecraftClient.getInstance();
		if (client.player == null || client.options.hudHidden) {
			return;
		}

		int y = 4;
		context.drawTextWithShadow(client.textRenderer, "Claude Visuals", 4, y, 0xFF55FFFF);
		y += 10;
		context.drawTextWithShadow(client.textRenderer, "FPS: " + client.getCurrentFps(), 4, y, 0xFFFFFFFF);
		y += 10;
		context.drawTextWithShadow(client.textRenderer,
				String.format("XYZ: %d %d %d", client.player.getBlockX(), client.player.getBlockY(), client.player.getBlockZ()),
				4, y, 0xFFFFFFFF);
		y += 12;

		for (Modules.Module m : Modules.ALL) {
			if (m.enabled && m != Modules.HUD) {
				context.drawTextWithShadow(client.textRenderer, m.name, 4, y, 0xFF55FF55);
				y += 10;
			}
		}
	}
}
