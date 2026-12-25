package honeydusk.render;

public interface CubeVertices {
    // the bytes one entity vertex takes: place, colour, texture place, overlay, light, normal
    int VERTEX_BYTES = 36;

    long honeydusk$reserve(int vertices);

    // the bytes one block vertex takes: place, colour, texture place, light, normal
    int BLOCK_VERTEX_BYTES = 32;

    long honeydusk$reserveBlock(int vertices);

    // writes a whole face, or says that it could not
    boolean honeydusk$quad(com.mojang.blaze3d.vertex.PoseStack.Pose pose, net.minecraft.client.renderer.block.model.BakedQuad quad, QuadInstance instance);
}
