package net.lopymine.ed.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.*;
import net.lopymine.ed.config.EntityDitheringConfig;
import net.lopymine.ed.thing.EntityRenderingMarker;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {

	@WrapOperation(
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher;renderSolidFeatures()V",
					ordinal = 0
			),
			method = "lambda$addMainPass$0"
	)
	private void markRendering1(FeatureRenderDispatcher instance, Operation<Void> original) {
		if (!EntityDitheringConfig.getInstance().isModEnabled()) {
			return;
		}
		EntityRenderingMarker.RENDERING_ENTITY.get().setEnabled(true);
		original.call(instance);
		EntityRenderingMarker.RENDERING_ENTITY.get().setEnabled(false);
	}

	@WrapOperation(
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher;renderTranslucentFeatures()V",
					ordinal = 0
			),
			method = "lambda$addMainPass$0"
	)
	private void markRendering2(FeatureRenderDispatcher instance, Operation<Void> original) {
		if (!EntityDitheringConfig.getInstance().isModEnabled()) {
			return;
		}
		EntityRenderingMarker.RENDERING_ENTITY.get().setEnabled(true);
		original.call(instance);
		EntityRenderingMarker.RENDERING_ENTITY.get().setEnabled(false);
	}

}
