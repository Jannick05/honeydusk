package honeydusk.mixin;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.llamalad7.mixinextras.sugar.Local;
import honeydusk.render.FogReach;
import honeydusk.render.FrameState;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.material.FogType;
import org.joml.Vector4f;
import honeydusk.visuals.Atmosphere;
import honeydusk.visuals.WaterAir;

@Mixin(FogRenderer.class)
abstract class FogRendererMixin {
    // before the fog is written for the shaders
    @Inject(require = 1, method = "setupFog", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;getDevice()Lcom/mojang/blaze3d/systems/GpuDevice;"))
    private void honeydusk$reach(Camera camera, int chunks, DeltaTracker delta, float darkness, ClientLevel level, CallbackInfoReturnable<Vector4f> info,
                                 @Local FogData made, @Local Vector4f color) {
        made.renderDistanceStart = Atmosphere.edgeStart(made.renderDistanceStart, made.renderDistanceEnd);
        FrameState.fogData = made;
        FrameState.fogColor = color;
        var fluid = camera.getFluidInCamera();
        FrameState.fogType = fluid == FogType.NONE ? FogType.ATMOSPHERIC : fluid;
        FogReach.update(made, color);
    }

    @Redirect(require = 0, method = "computeFogColor", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getWaterVision()F"))
    private float honeydusk$sight(LocalPlayer player) {
        return WaterAir.sight(player.getWaterVision());
    }
}
