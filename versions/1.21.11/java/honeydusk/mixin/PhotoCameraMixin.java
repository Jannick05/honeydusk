package honeydusk.mixin;

import honeydusk.photo.PhotoMode;
import net.minecraft.client.Camera;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
abstract class PhotoCameraMixin implements PhotoMode.Mount {
    @Shadow @Final private Quaternionf rotation;
    @Shadow @Final private Vector3f forwards;
    @Shadow @Final private Vector3f up;
    @Shadow @Final private Vector3f left;
    @Shadow private boolean detached;

    @Shadow protected abstract void setRotation(float yRot, float xRot);

    @Shadow protected abstract void setPosition(Vec3 position);

    @Inject(method = "setup", at = @At("HEAD"))
    private void honeydusk$photoFrame(CallbackInfo info) { PhotoMode.frame(); }

    @Inject(method = "setup", at = @At("TAIL"))
    private void honeydusk$photoPlace(CallbackInfo info) { PhotoMode.mount((Camera) (Object) this, this); }

    @Override
    public void honeydusk$stand(Vec3 place, float yaw, float pitch, float roll, boolean figure) {
        setPosition(place);
        setRotation(yaw, pitch);
        detached = figure;
        if (roll == 0.0f) return;
        rotation.rotateZ(roll);
        forwards.set(0.0f, 0.0f, -1.0f).rotate(rotation);
        up.set(0.0f, 1.0f, 0.0f).rotate(rotation);
        left.set(-1.0f, 0.0f, 0.0f).rotate(rotation);
    }
}
