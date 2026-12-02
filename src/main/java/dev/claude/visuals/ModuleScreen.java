package dev.claude.visuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ModuleScreen extends Screen {
	public ModuleScreen() {
		super(Text.literal("Claude Visuals"));
	}

	@Override
	protected void init() {
		int y = 40;
		for (Modules.Module module : Modules.ALL) {
			ButtonWidget button = ButtonWidget.builder(label(module), b -> {
				module.toggle();
				b.setMessage(label(module));
				Config.save();
			}).dimensions(width / 2 - 110, y, 220, 20).build();
			addDrawableChild(button);
			y += 24;
		}
		addDrawableChild(ButtonWidget.builder(Text.literal("Готово"), b -> close())
				.dimensions(width / 2 - 50, y + 8, 100, 20).build());
	}

	private static Text label(Modules.Module module) {
		return Text.literal(module.name + ": " + (module.enabled ? "ВКЛ" : "ВЫКЛ"));
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		super.render(context, mouseX, mouseY, delta);
		context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 20, 0xFFFFFFFF);
	}

	@Override
	public boolean shouldPause() {
		return false;
	}

	@Override
	public void close() {
		Config.save();
		super.close();
	}
}
