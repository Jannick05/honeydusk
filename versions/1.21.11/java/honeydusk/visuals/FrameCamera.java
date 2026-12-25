package honeydusk.visuals;

import net.minecraft.client.Minecraft;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import honeydusk.render.FrameState;

public final class FrameCamera {
    static final Matrix4f projection = new Matrix4f();
    // the camera's rotation alone
    static final Matrix4f view = new Matrix4f();
    static final float[] fogColor = new float[3];
    // where the fog starts and where it closes in, in blocks, 0 when it is not known
    static float fogStart, fogEnd;
    public static FogType medium = FogType.NONE;
    static Vec3 pos = Vec3.ZERO;

    private FrameCamera() {}

    static boolean read(Minecraft game) {
        var camera = game.gameRenderer.getLevelRenderState().cameraRenderState;
        if (camera == null) return false;
        var fog = FrameState.fogData;
        projection.set(FrameState.projectionMatrix);
        view.rotation(game.gameRenderer.getMainCamera().rotation().conjugate(new Quaternionf()));
        float air = fog.environmentalEnd, edge = fog.renderDistanceEnd;
        boolean airNearer = air > 1.0f && (edge <= 1.0f || air < edge);
        fogEnd = airNearer ? air : edge;
        fogStart = airNearer ? fog.environmentalStart : fog.renderDistanceStart;
        if (FrameState.fogColor != null) {
            fogColor[0] = FrameState.fogColor.x();
            fogColor[1] = FrameState.fogColor.y();
            fogColor[2] = FrameState.fogColor.z();
        }
        medium = FrameState.fogType;
        pos = camera.pos;
        return true;
    }
}