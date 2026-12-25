package honeydusk.mixin;

import com.mojang.blaze3d.vertex.VertexConsumer;
import honeydusk.visuals.BiomeTints;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.client.renderer.block.LiquidBlockRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LiquidBlockRenderer.class)
abstract class FluidRendererMixin {
    @ModifyVariable(method = "tesselate", ordinal = 0, at = @At("STORE"))
    private int honeydusk$lavaCast(int color, BlockAndTintGetter level, BlockPos pos, VertexConsumer output, BlockState state, FluidState fluid) {
        return fluid.is(FluidTags.LAVA) ? BiomeTints.lavaAt(pos) : color;
    }
}