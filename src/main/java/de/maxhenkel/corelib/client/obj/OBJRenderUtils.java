package de.maxhenkel.corelib.client.obj;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import net.minecraft.client.renderer.RenderPassLayouts;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.EntityRenderPipelineVariant;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;

import java.util.function.Function;

class OBJRenderUtils {

    public static final RenderPipeline ENTITY_CUTOUT_TRIANGLES_PIPELINE = RenderPipelines.entity(new RenderPipelines.EntityParameters(EntityRenderPipelineVariant.CUTOUT, null))
            .toBuilder()
            .withLocation("pipeline/entity_cutout_triangles")
            .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
            .build();

    public static void onRegisterPipelines(RegisterRenderPipelinesEvent event) {
        event.registerStaticPipeline(ENTITY_CUTOUT_TRIANGLES_PIPELINE, RenderPassLayouts.COLOR_DEPTH);
    }

    public static final Function<Identifier, RenderType> ENTITY_CUTOUT_TRIANGLES = Util.memoize(
            texture -> {
                RenderSetup state = RenderSetup.nonOitBuilder(ENTITY_CUTOUT_TRIANGLES_PIPELINE)
                        .withTexture("Sampler0", texture)
                        .useLightmap()
                        .useOverlay()
                        .affectsCrumbling()
                        .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                        .createRenderSetup();
                return RenderType.create("entity_cutout_triangles", state);
            }
    );

}
