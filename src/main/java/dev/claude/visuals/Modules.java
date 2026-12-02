package dev.claude.visuals;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

import java.util.List;

public final class Modules {
	public static final class Module {
		public final String name;
		public final String description;
		public boolean enabled;

		Module(String name, String description, boolean enabled) {
			this.name = name;
			this.description = description;
			this.enabled = enabled;
		}

		public void toggle() {
			enabled = !enabled;
		}
	}

	public static final Module AUTO_TOTEM = new Module("AutoTotem", "Держит тотем бессмертия во второй руке", true);
	public static final Module NO_RENDER = new Module("NoRender", "Отключает частицы и оверлей огня (меньше лагов)", false);
	public static final Module LOW_FIRE = new Module("LowFire", "Опускает огонь на экране, чтобы он не закрывал обзор", true);
	public static final Module FULLBRIGHT = new Module("Fullbright", "Полная яркость (клиентский ночной взор)", false);
	public static final Module AUTO_SPRINT = new Module("AutoSprint", "Автоматический бег при движении вперёд", false);
	public static final Module ZOOM = new Module("Zoom", "Приближение при удержании клавиши (по умолчанию C)", true);
	public static final Module HUD = new Module("HUD", "FPS, координаты и список включённых модулей", true);

	public static final List<Module> ALL = List.of(
			AUTO_TOTEM, NO_RENDER, LOW_FIRE, FULLBRIGHT, AUTO_SPRINT, ZOOM, HUD);

	private static int totemCooldown = 0;
	private static boolean fullbrightApplied = false;

	private Modules() {
	}

	public static boolean zoomActive() {
		return ZOOM.enabled && ClaudeVisualsClient.ZOOM_KEY != null && ClaudeVisualsClient.ZOOM_KEY.isPressed();
	}

	public static void tick(MinecraftClient client) {
		ClientPlayerEntity player = client.player;
		if (player == null) {
			fullbrightApplied = false;
			return;
		}

		tickFullbright(player);
		tickAutoSprint(client, player);
		tickAutoTotem(client, player);
	}

	private static void tickFullbright(ClientPlayerEntity player) {
		if (FULLBRIGHT.enabled) {
			StatusEffectInstance current = player.getStatusEffect(StatusEffects.NIGHT_VISION);
			if (current == null || current.getDuration() < 400) {
				player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 1000, 0, false, false));
			}
			fullbrightApplied = true;
		} else if (fullbrightApplied) {
			player.removeStatusEffect(StatusEffects.NIGHT_VISION);
			fullbrightApplied = false;
		}
	}

	private static void tickAutoSprint(MinecraftClient client, ClientPlayerEntity player) {
		if (AUTO_SPRINT.enabled && client.options.forwardKey.isPressed() && !player.isSneaking()) {
			client.options.sprintKey.setPressed(true);
		}
	}

	private static void tickAutoTotem(MinecraftClient client, ClientPlayerEntity player) {
		if (!AUTO_TOTEM.enabled || client.interactionManager == null || client.currentScreen != null) {
			return;
		}
		if (totemCooldown > 0) {
			totemCooldown--;
			return;
		}
		if (player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
			return;
		}

		PlayerInventory inventory = player.getInventory();
		for (int i = 0; i < 36; i++) {
			if (inventory.getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
				// Хотбар (0-8) -> слоты контейнера 36-44, основной инвентарь (9-35) -> 9-35
				int containerSlot = i < 9 ? i + 36 : i;
				// button 40 = обмен с левой рукой
				client.interactionManager.clickSlot(
						player.playerScreenHandler.syncId, containerSlot, 40, SlotActionType.SWAP, player);
				totemCooldown = 3;
				return;
			}
		}
	}
}
