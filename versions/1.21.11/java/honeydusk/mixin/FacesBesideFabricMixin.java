package honeydusk.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import honeydusk.render.LeafCulling;

// the same faces of leaves are left out where Fabric API builds the blocks
@Pseudo
@Mixin(targets = "net.fabricmc.fabric.impl.client.indigo.renderer.render.BlockRenderInfo", remap = false)
abstract class FacesBesideFabricMixin {
    @Shadow public BlockState blockState;

    @Redirect(method = "shouldDrawSide", require = 0, at = @At(value = "INVOKE", remap = true, target = "Lnet/minecraft/world/level/BlockAndTintGetter;"
            + "getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"))
    private BlockState honeydusk$beside(BlockAndTintGetter level, BlockPos neighbor, Direction face) {
        return LeafCulling.beside(level, blockState, face, neighbor);
    }
}
