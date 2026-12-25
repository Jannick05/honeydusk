package honeydusk.render;

import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.world.level.material.FogType;
import org.joml.Matrix4f;
import org.joml.Vector4f;

// what later versions of the game keep with the camera of the frame
public final class FrameState {
    // without the bobbing of the walk
    public static final Matrix4f projectionMatrix = new Matrix4f();
    public static FogData fogData = new FogData();
    public static Vector4f fogColor;
    public static FogType fogType = FogType.NONE;

    private FrameState() {}
}
