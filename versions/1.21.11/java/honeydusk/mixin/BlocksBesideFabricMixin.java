package honeydusk.mixin;

import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import honeydusk.visuals.Doors;

// Fabric API builds the blocks of the land with a renderer of its own, a door that is swinging is left out of it
@Pseudo
@Mixin(targets = "net.fabricmc.fabric.impl.client.indigo.renderer.render.TerrainRenderContext", remap = false)
abstract class BlocksBesideFabricMixin {
    @Inject(method = "bufferModel", at = @At("HEAD"), cancellable = true, require = 0)
    private void honeydusk$inSight(BlockStateModel model, BlockState state, BlockPos pos, CallbackInfo info) {
        if (Doors.hides(pos, state)) info.cancel();
    }
}
