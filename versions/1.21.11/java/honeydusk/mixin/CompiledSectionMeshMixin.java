package honeydusk.mixin;

import java.util.Map;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.chunk.CompiledSectionMesh;
import net.minecraft.client.renderer.chunk.SectionMesh;
import net.minecraft.client.renderer.chunk.SectionCompiler;
import net.minecraft.client.renderer.chunk.TranslucencyPointOfView;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import honeydusk.render.FaceCulling;
import honeydusk.render.SectionBounds;
import honeydusk.render.TerrainBatches;

@Mixin(CompiledSectionMesh.class)
abstract class CompiledSectionMeshMixin implements FaceCulling.Access, SectionBounds.Access {
    @Unique private FaceCulling.Groups honeydusk$groups;
    @Unique private long honeydusk$bounds = SectionBounds.WHOLE;
    @Unique private TerrainBatches.Plan honeydusk$plan;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void honeydusk$group(TranslucencyPointOfView pointOfView, SectionCompiler.Results results, CallbackInfo info) {
        honeydusk$bounds = SectionBounds.of(results);
        honeydusk$groups = FaceCulling.group(results);
    }

    @Override public FaceCulling.Groups honeydusk$groups() { return honeydusk$groups; }

    // the order of the clear faces has a buffer of its own, which is written again as the camera moves
    @Inject(require = 1, method = "uploadLayerIndexBuffer", at = @At("HEAD"))
    private void honeydusk$indicesWritten(CallbackInfo info) { TerrainBatches.bufferWritten(); }

    @Override public TerrainBatches.Plan honeydusk$plan() { return honeydusk$plan; }

    @Override public void honeydusk$plan(TerrainBatches.Plan plan) { honeydusk$plan = plan; }

    @Override public long honeydusk$bounds() { return honeydusk$bounds; }
}
