package honeydusk.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.builders.UVPair;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.ARGB;
import org.joml.Vector3f;

// the colour and light of a face corner by corner, which this version of the game hands over as loose numbers
public final class QuadInstance {
    private final int[] colors = {-1, -1, -1, -1}, lights = new int[4];
    private final Vector3f place = new Vector3f(), normal = new Vector3f();
    private int overlay;

    public QuadInstance set(float[] shades, float red, float green, float blue, float alpha, int[] light, int overlayCoords) {
        for (int corner = 0; corner < 4; corner++) {
            float shade = shades[corner];
            colors[corner] = ARGB.colorFromFloat(alpha, shade * red, shade * green, shade * blue);
            lights[corner] = light[corner];
        }
        overlay = overlayCoords;
        return this;
    }

    public QuadInstance set(float red, float green, float blue, float alpha, int light, int overlayCoords) {
        setColor(ARGB.colorFromFloat(alpha, red, green, blue));
        setLightCoords(light);
        overlay = overlayCoords;
        return this;
    }

    public int getColor(int corner) { return colors[corner]; }

    public void setColor(int corner, int color) { colors[corner] = color; }

    public void setColor(int color) { java.util.Arrays.fill(colors, color); }

    public int getLightCoords(int corner) { return lights[corner]; }

    public int getLightCoordsWithEmission(int corner, int emission) { return LightTexture.lightCoordsWithEmission(lights[corner], emission); }

    public void setLightCoords(int light) { java.util.Arrays.fill(lights, light); }

    public int overlayCoords() { return overlay; }

    public void setOverlayCoords(int overlayCoords) { overlay = overlayCoords; }

    // writes the face, all at once where the buffer can
    public void put(VertexConsumer into, PoseStack.Pose pose, BakedQuad quad) {
        if (into instanceof CubeVertices fast && fast.honeydusk$quad(pose, quad, this)) return;
        pose.transformNormal(quad.direction().getUnitVec3f(), normal);
        for (int corner = 0; corner < 4; corner++) {
            pose.pose().transformPosition(quad.position(corner), place);
            long uv = quad.packedUV(corner);
            into.addVertex(place.x(), place.y(), place.z(), colors[corner], UVPair.unpackU(uv), UVPair.unpackV(uv), overlay,
                    getLightCoordsWithEmission(corner, quad.lightEmission()), normal.x(), normal.y(), normal.z());
        }
    }
}
