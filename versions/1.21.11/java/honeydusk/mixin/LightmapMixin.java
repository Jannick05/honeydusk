package honeydusk.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.util.ARGB;
import net.minecraft.world.attribute.EnvironmentAttributes;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import honeydusk.HoneyduskOptions;
import honeydusk.visuals.Atmosphere;

@Mixin(LightTexture.class)
abstract class LightmapMixin {
    // how bright the dark is to a cat's eyes, where the brightness slider ends at 1
    private static final float CAT_EYES = 9.0f;
    private static final String FLOAT = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;";
    private static final String COLOR = "Lcom/mojang/blaze3d/buffers/Std140Builder;putVec3(Lorg/joml/Vector3fc;)Lcom/mojang/blaze3d/buffers/Std140Builder;";

    // the light of this frame, null while the game's own holds
    @Unique private Vector3f honeydusk$sky, honeydusk$ambient;

    @Inject(method = "updateLightTexture", at = @At("HEAD"))
    private void honeydusk$frame(float partialTick, CallbackInfo info) { Atmosphere.frame(partialTick); }

    @ModifyArg(method = "updateLightTexture", at = @At(value = "INVOKE", target = FLOAT, ordinal = 1))
    private float honeydusk$air(float skyFactor) {
        honeydusk$sky = honeydusk$ambient = null;
        if (!Atmosphere.ready()) return skyFactor;
        var game = Minecraft.getInstance();
        honeydusk$sky = ARGB.vector3fFromRGB24(game.gameRenderer.getMainCamera().attributeProbe().getValue(EnvironmentAttributes.SKY_LIGHT_COLOR, 1.0f));
        var ambient = new Vector3f(-1.0f);
        // the shader of this version has a tint of its own for lamps, only the glow of the air goes over
        float factor = Atmosphere.lightmap(honeydusk$sky, skyFactor, ambient, new Vector3f());
        float share = game.level.dimensionType().ambientLight();
        // the game mixes the ambient light in by this share, where the atmosphere names the whole of it
        if (ambient.x >= 0.0f && share > 0.0f) honeydusk$ambient = ambient.div(share);
        return factor;
    }

    // cat's eyes: the game's own brightness setting, carried far past where its slider ends
    @ModifyArg(method = "updateLightTexture", at = @At(value = "INVOKE", target = FLOAT, ordinal = 6))
    private float honeydusk$catEyes(float brightness) { return HoneyduskOptions.catEyes() ? CAT_EYES : brightness; }

    @ModifyArg(method = "updateLightTexture", at = @At(value = "INVOKE", target = COLOR, ordinal = 0))
    private Vector3fc honeydusk$skyLight(Vector3fc color) { return honeydusk$sky == null ? color : honeydusk$sky; }

    @ModifyArg(method = "updateLightTexture", at = @At(value = "INVOKE", target = COLOR, ordinal = 1))
    private Vector3fc honeydusk$airGlow(Vector3fc color) { return honeydusk$ambient == null ? color : honeydusk$ambient; }
}
