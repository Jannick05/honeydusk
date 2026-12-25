package honeydusk.mixin;

import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import honeydusk.photo.PhotoMode;

@Mixin(GameRenderer.class)
abstract class PhotoFieldMixin {
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void honeydusk$photoField(Camera camera, float partialTick, boolean world, CallbackInfoReturnable<Float> field) {
        if (world && PhotoMode.on()) field.setReturnValue(PhotoMode.field(field.getReturnValue()));
    }
}
