package net.lopymine.ed.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.*;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.lopymine.dl.thing.RenderingMarker;
import net.lopymine.ed.config.EntityDitheringConfig;
import net.lopymine.ed.thing.EntityRenderingMarker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;

@Mixin(targets = "com.mojang.blaze3d.opengl.GlCommandEncoder")
public class GlCommandEncoderMixin {

	@WrapOperation(at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/pipeline/RenderPipeline;isCull()Z"), method = "applyPipelineState")
	private boolean enableCulling(RenderPipeline instance, Operation<Boolean> original) {
		if (RenderingMarker.API_DITHERING_RENDERING.get().isEnabled()
				&& EntityRenderingMarker.RENDERING_ENTITY.get().isEnabled()
				&& EntityDitheringConfig.getInstance().isModEnabled()
				&& instance.getLocation().getPath().endsWith("/dithering")) {
			return EntityDitheringConfig.getInstance().isCullingEnabled();
		}
		return original.call(instance);
	}
	
}
