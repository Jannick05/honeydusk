package honeydusk.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.chunk.RenderSectionRegion;
import net.minecraft.client.renderer.chunk.SectionCompiler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import honeydusk.render.BuriedBlocks;
import honeydusk.visuals.Doors;

// a solid block with solid ones all around is left out of the land, and so is a door that is swinging, which is drawn on its own until it comes to rest
@Mixin(SectionCompiler.class)
abstract class MeshedBlocksMixin {
    @ModifyExpressionValue(method = "compile", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/block/state/BlockState;getRenderShape()Lnet/minecraft/world/level/block/RenderShape;"))
    private RenderShape honeydusk$inSight(RenderShape shape, @Local(argsOnly = true) RenderSectionRegion level, @Local(ordinal = 2) BlockPos pos, @Local BlockState state) {
        boolean hidden = state.isSolidRender() ? (Object) level instanceof BuriedBlocks region && region.honeydusk$buried(pos) : Doors.hides(pos, state);
        return hidden ? RenderShape.INVISIBLE : shape;
    }
}
