package net.lopymine.ed.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.lopymine.dl.thing.RenderingMarker;
import net.lopymine.ed.config.EntityDitheringConfig;
import net.lopymine.ed.dithering.DitheringManager;
import net.lopymine.ed.utils.RenderStateWithUUID;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

//? if >=26.1 {
/*import net.minecraft.client.renderer.state.level.CameraRenderState;
*///?} else {
import net.minecraft.client.renderer.state.CameraRenderState;
//?}

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {

	@Inject(at = @At("RETURN"), method = "extractEntity")
	private void inject(CallbackInfoReturnable<EntityRenderState> cir, @Local(argsOnly = true) Entity entity) {
		((RenderStateWithUUID) cir.getReturnValue()).entityDithering$setUUID(entity.getUUID());
	}

	@Inject(at = @At("HEAD"), method = "submit")
	private void markEntity1(EntityRenderState entityRenderState, CameraRenderState cameraRenderState, double d, double e, double f, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CallbackInfo ci) {
		if (!EntityDitheringConfig.getInstance().isModEnabled()) {
			return;
		}
		RenderStateWithUUID state = (RenderStateWithUUID) entityRenderState;
		boolean bl = DitheringManager.shouldDither(entityRenderState.entityType, state.entityDithering$getUUID());
		state.entityDithering$setUUID(null);
		RenderingMarker.DITHERING_ENABLED.get().setEnabled(bl);
		if (bl) {
			DitheringManager.updateBuffer();
		}
	}

	@Inject(at = @At("TAIL"), method = "submit")
	private void markEntity2(EntityRenderState entityRenderState, CameraRenderState cameraRenderState, double d, double e, double f, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CallbackInfo ci) {
		if (!EntityDitheringConfig.getInstance().isModEnabled()) {
			return;
		}
		RenderingMarker.DITHERING_ENABLED.get().setEnabled(false);
	}

}
