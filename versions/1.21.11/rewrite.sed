s/net\.minecraft\.client\.gui\.GuiGraphicsExtractor/net.minecraft.client.gui.GuiGraphics/g
s#net/minecraft/client/gui/GuiGraphicsExtractor#net/minecraft/client/gui/GuiGraphics#g
s/net\.minecraft\.client\.renderer\.block\.BlockAndTintGetter/net.minecraft.world.level.BlockAndTintGetter/g
s#net/minecraft/client/renderer/block/BlockAndTintGetter#net/minecraft/world/level/BlockAndTintGetter#g
s/net\.minecraft\.world\.level\.BlockAndLightGetter/net.minecraft.world.level.BlockAndTintGetter/g
s#net/minecraft/world/level/BlockAndLightGetter#net/minecraft/world/level/BlockAndTintGetter#g
s/net\.minecraft\.client\.resources\.model\.geometry\.BakedQuad/net.minecraft.client.renderer.block.model.BakedQuad/g
s#net/minecraft/client/resources/model/geometry/BakedQuad#net/minecraft/client/renderer/block/model/BakedQuad#g
s/net\.minecraft\.client\.renderer\.block\.FluidRenderer/net.minecraft.client.renderer.block.LiquidBlockRenderer/g
s#net/minecraft/client/renderer/block/FluidRenderer#net/minecraft/client/renderer/block/LiquidBlockRenderer#g
s/net\.minecraft\.client\.renderer\.state\.level\./net.minecraft.client.renderer.state./g
s#net/minecraft/client/renderer/state/level/#net/minecraft/client/renderer/state/#g
s/net\.minecraft\.client\.renderer\.state\.gui\./net.minecraft.client.gui.render.state./g
s#net/minecraft/client/renderer/state/gui/#net/minecraft/client/gui/render/state/#g
s/net\.minecraft\.client\.multiplayer\.chat\.GuiMessage/net.minecraft.client.GuiMessage/g
s#net/minecraft/client/multiplayer/chat/GuiMessage#net/minecraft/client/GuiMessage#g
s/net\.minecraft\.client\.renderer\.block\.dispatch\.BlockStateModelPart/net.minecraft.client.renderer.block.model.BlockModelPart/g
s#net/minecraft/client/renderer/block/dispatch/BlockStateModelPart#net/minecraft/client/renderer/block/model/BlockModelPart#g
s/net\.minecraft\.client\.renderer\.block\.dispatch\./net.minecraft.client.renderer.block.model./g
s#net/minecraft/client/renderer/block/dispatch/#net/minecraft/client/renderer/block/model/#g
s/net\.minecraft\.client\.resources\.model\.cuboid\./net.minecraft.client.renderer.block.model./g
s#net/minecraft/client/resources/model/cuboid/#net/minecraft/client/renderer/block/model/#g
s/net\.minecraft\.client\.gui\.components\.PlayerFaceExtractor/net.minecraft.client.gui.components.PlayerFaceRenderer/g
s#net/minecraft/client/gui/components/PlayerFaceExtractor#net/minecraft/client/gui/components/PlayerFaceRenderer#g
s/net\.minecraft\.util\.LightCoordsUtil/net.minecraft.client.renderer.LightTexture/g
s#net/minecraft/util/LightCoordsUtil#net/minecraft/client/renderer/LightTexture#g
s/\bGuiGraphicsExtractor\b/GuiGraphics/g
s/\bBlockAndLightGetter\b/BlockAndTintGetter/g
s/\bFluidRenderer\b/LiquidBlockRenderer/g
s/\bBlockStateModelPart\b/BlockModelPart/g
s/\bLightCoordsUtil\b/LightTexture/g
s/PlayerFaceExtractor\.extractRenderState(/PlayerFaceRenderer.draw(/
s/PlayerFaceExtractor/PlayerFaceRenderer/g
s/\bgraphics\.text(/graphics.drawString(/g
s/\bsuper\.text(/super.drawString(/
s/public void text(Font/public void drawString(Font/
s/\bgraphics\.item(/graphics.renderItem(/
s/\bgraphics\.itemDecorations(/graphics.renderItemDecorations(/
s/\bgraphics\.map(/graphics.submitMapRenderState(/
s/\bgraphics\.skin(/graphics.submitSkinRenderState(/
s/public void extractImage(/public void renderImage(/
s/public void extractBackground(GuiGraphics/public void renderBackground(GuiGraphics/
s/public void extractRenderState(GuiGraphics/public void render(GuiGraphics/
s/super\.extractRenderState(graphics/super.render(graphics/
s/"extract\(Background\|BlurredBackground\|BossOverlay\|CameraOverlays\|Contents\|DebugOverlay\|Effects\|FloatingItem\|Food\|ItemHotbar\|Lines\|SavingIndicator\|Scrollbar\|Slot\|Tooltip\|Vignette\)"/"render\1"/g
s/net\.minecraft\.client\.renderer\.LevelRenderer\.getLightCoords(/net.minecraft.client.renderer.LevelRenderer.getLightColor(/g
s/chunk\.getPos()\.\([xz]\)()/chunk.getPos().\1/g
s/chunkPosition()\.\([xz]\)()/chunkPosition().\1/g
s/ChunkPos\.pack(/ChunkPos.asLong(/g
s/RenderSystem\.getDevice()\.isZZeroToOne()/false/
s/\.translucent()/.sortOnUpload()/g
s/gameRenderer\.lightmap()/gameRenderer.lightTexture().getTextureView()/
s/gameRenderer\.getGameRenderState()\.levelRenderState/gameRenderer.getLevelRenderState()/
s/Minecraft\.getInstance()\.gameRenderer\.getLevelRenderState()\.cameraRenderState\.\(fogData\|fogType\|projectionMatrix\)/honeydusk.render.FrameState.\1/
s/player\.sendSystemMessage(\(.*\));$/player.displayClientMessage(\1, false);/
s/\.resizeGui()/.resizeDisplay()/
s/state\.addGuiElement(/state.submitGuiElement(/
s/level\.getOverworldClockTime()/level.getDayTime()/
s/com\.mojang\.blaze3d\.vertex\.QuadInstance/honeydusk.render.QuadInstance/
s/quad\.materialInfo()\.\(lightEmission\|tintIndex\)()/quad.\1()/g
s/BlockColors()\.getTintSource(state, 0) == null/BlockColors().getColor(state, null, null, 0) == -1/
s/getModelManager()\.getBlockStateModelSet()\.getParticleMaterial(state)\.sprite()/getBlockRenderer().getBlockModelShaper().getParticleIcon(state)/
