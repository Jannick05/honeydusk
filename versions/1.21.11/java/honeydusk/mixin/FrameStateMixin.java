package honeydusk.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import honeydusk.render.FrameState;

@Mixin(GameRenderer.class)
abstract class FrameStateMixin {
    @ModifyExpressionValue(require = 1, method = "renderLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GameRenderer;getProjectionMatrix(F)Lorg/joml/Matrix4f;"))
    private Matrix4f honeydusk$projection(Matrix4f made) {
        FrameState.projectionMatrix.set(made);
        return made;
    }
}
