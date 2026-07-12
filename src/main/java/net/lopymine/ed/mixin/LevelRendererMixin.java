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

	//? if >=26.2 {
	/*@WrapOperation(
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;executeSolid()V",
					ordinal = 0
			),
			method = "lambda$addMainPass$0"
	)
	private void markRendering1(FeatureRenderDispatcher.PreparedFrame instance, Operation<Void> original) {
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
					target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;executeTranslucent()V",
					ordinal = 0
			),
			method = "lambda$addMainPass$0"
	)
	private void markRendering2(FeatureRenderDispatcher.PreparedFrame instance, Operation<Void> original) {
		if (!EntityDitheringConfig.getInstance().isModEnabled()) {
			return;
		}
		EntityRenderingMarker.RENDERING_ENTITY.get().setEnabled(true);
		original.call(instance);
		EntityRenderingMarker.RENDERING_ENTITY.get().setEnabled(false);
	}
	*///?} elif >=26.1 {
	/*@WrapOperation(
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
	*///?} else {
	@WrapOperation(
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher;renderAllFeatures()V",
					ordinal = 0
			),
			//? if fabric {
			/*method = "method_62214"
			*///?} else {
			method = "lambda$addMainPass$1"
			//?}
	)
	private void markRendering1(FeatureRenderDispatcher instance, Operation<Void> original) {
		if (!EntityDitheringConfig.getInstance().isModEnabled()) {
			return;
		}
		EntityRenderingMarker.RENDERING_ENTITY.get().setEnabled(true);
		original.call(instance);
		EntityRenderingMarker.RENDERING_ENTITY.get().setEnabled(false);
	}
	//?}

}
