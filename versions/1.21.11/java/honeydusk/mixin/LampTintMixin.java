package honeydusk.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import honeydusk.light.CornerShade;
import honeydusk.light.LampTints;
import honeydusk.render.QuadInstance;

@Mixin(ModelBlockRenderer.class)
abstract class LampTintMixin {
    // the workers that build the land share one renderer
    @Unique private static final ThreadLocal<QuadInstance> honeydusk$face = ThreadLocal.withInitial(QuadInstance::new);

    @Redirect(require = 1, method = "putQuadData", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;"
            + "putBulkData(Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lnet/minecraft/client/renderer/block/model/BakedQuad;[FFFFF[II)V"))
    private void honeydusk$lamps(VertexConsumer output, PoseStack.Pose pose, BakedQuad quad, float[] shades, float red, float green, float blue, float alpha,
                                 int[] light, int overlay, @Local(argsOnly = true) BlockPos pos) {
        var face = honeydusk$face.get().set(shades, red, green, blue, alpha, light, overlay);
        if (CornerShade.on()) CornerShade.deepen(face);
        LampTints.tint(pos, quad, face);
        face.put(output, pose, quad);
    }
}
