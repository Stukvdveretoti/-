package dev.claude.visuals.mixin;

import dev.claude.visuals.Modules;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameOverlayRenderer.class)
public class InGameOverlayRendererMixin {
	/** NoRender: полностью убрать огонь на экране. */
	@Inject(method = "renderFireOverlay", at = @At("HEAD"), cancellable = true)
	private static void claudevisuals$noFire(MatrixStack matrices, VertexConsumerProvider vertexConsumers, CallbackInfo ci) {
		if (Modules.NO_RENDER.enabled) {
			ci.cancel();
		}
	}

	/** LowFire: опустить огонь вниз экрана. */
	@Inject(method = "renderFireOverlay", at = @At("HEAD"))
	private static void claudevisuals$lowFireStart(MatrixStack matrices, VertexConsumerProvider vertexConsumers, CallbackInfo ci) {
		if (Modules.LOW_FIRE.enabled && !Modules.NO_RENDER.enabled) {
			matrices.push();
			matrices.translate(0.0F, -0.3F, 0.0F);
		}
	}

	@Inject(method = "renderFireOverlay", at = @At("RETURN"))
	private static void claudevisuals$lowFireEnd(MatrixStack matrices, VertexConsumerProvider vertexConsumers, CallbackInfo ci) {
		if (Modules.LOW_FIRE.enabled && !Modules.NO_RENDER.enabled) {
			matrices.pop();
		}
	}
}
