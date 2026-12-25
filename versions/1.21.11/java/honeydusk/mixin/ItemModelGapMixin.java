package honeydusk.mixin;

import java.util.Map;
import net.minecraft.client.renderer.block.model.ItemModelGenerator;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import honeydusk.HoneyduskOptions;

@Mixin(ItemModelGenerator.class)
abstract class ItemModelGapMixin {
    private static final String SIDE = "Lnet/minecraft/client/renderer/block/model/BlockElement;<init>(Lorg/joml/Vector3fc;Lorg/joml/Vector3fc;Ljava/util/Map;)V";
    // how far a side grows each way, in sixteenths of a block
    private static final float GROW = 0.004f;

    // moves a corner away from the one across, sides of no width grow toward the second
    private static Vector3fc honeydusk$grown(Vector3fc corner, Vector3fc from, Vector3fc to, float way) {
        if (!HoneyduskOptions.modelGapFix()) return corner;
        return new Vector3f(corner.x() + (from.x() > to.x() ? -way : way), corner.y() + (from.y() > to.y() ? -way : way), corner.z() + (from.z() > to.z() ? -way : way));
    }

    @ModifyArg(require = 0, method = "createSideElements", at = @At(value = "INVOKE", target = SIDE), index = 0)
    private static Vector3fc honeydusk$near(Vector3fc from, Vector3fc to, Map<?, ?> faces) { return honeydusk$grown(from, from, to, -GROW); }

    @ModifyArg(require = 0, method = "createSideElements", at = @At(value = "INVOKE", target = SIDE), index = 1)
    private static Vector3fc honeydusk$far(Vector3fc from, Vector3fc to, Map<?, ?> faces) { return honeydusk$grown(to, from, to, GROW); }
}
