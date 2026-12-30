package pl.koks.kukirin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;

public class ScooterLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private static final int BLACK = 0xFF151515, GRAY = 0xFF4A4D52, ORANGE = 0xFFE8761E,
            SILVER = 0xFF9AA0A6, WHITE = 0xFFF4F6FF, RED = 0xFFC62828;

    public ScooterLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent) {
        super(parent);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int light,
                       AvatarRenderState state, float yRot, float xRot) {
        var player = Minecraft.getInstance().player;
        if (!KoksKukirin.riding || player == null || state.id != player.getId() || state.isInvisible) return;

        collector.submitCustomGeometry(poseStack, RenderTypes.entitySolid(KoksKukirin.id("textures/white.png")),
                (pose, buf) -> {
                    // wymiary w pikselach modelu: y rosnie w dol, ziemia = 24, przod = -z
                    box(pose, buf, light, -1.5f, 18.3f, -17f, 1.5f, 21.7f, -9f, BLACK, 0f);
                    box(pose, buf, light, -1.45f, 16.8f, -16.2f, 1.45f, 23.2f, -9.8f, BLACK, 0f);
                    box(pose, buf, light, -1.4f, 16f, -14.7f, 1.4f, 24f, -11.3f, BLACK, 0f);
                    box(pose, buf, light, -1.65f, 18f, -15f, 1.65f, 22f, -11f, SILVER, 0f);
                    box(pose, buf, light, -1.75f, 18.7f, -14.3f, 1.75f, 21.3f, -11.7f, BLACK, 0f);
                    box(pose, buf, light, -1.9f, 19.4f, -13.6f, 1.9f, 20.6f, -12.4f, ORANGE, 0f);
                    box(pose, buf, light, -1.8f, 14.6f, -15.6f, 1.8f, 15.6f, -10.4f, BLACK, 0f);
                    box(pose, buf, light, -1.8f, 15.3f, -17.2f, 1.8f, 16.6f, -15.4f, BLACK, 0f);
                    box(pose, buf, light, -1.8f, 15.3f, -10.6f, 1.8f, 16.6f, -8.8f, BLACK, 0f);
                    box(pose, buf, light, -1.5f, 18.3f, 8f, 1.5f, 21.7f, 16f, BLACK, 0f);
                    box(pose, buf, light, -1.45f, 16.8f, 8.8f, 1.45f, 23.2f, 15.2f, BLACK, 0f);
                    box(pose, buf, light, -1.4f, 16f, 10.3f, 1.4f, 24f, 13.7f, BLACK, 0f);
                    box(pose, buf, light, -1.65f, 18f, 10f, 1.65f, 22f, 14f, SILVER, 0f);
                    box(pose, buf, light, -1.75f, 18.7f, 10.7f, 1.75f, 21.3f, 13.3f, BLACK, 0f);
                    box(pose, buf, light, -1.9f, 19.4f, 11.4f, 1.9f, 20.6f, 12.6f, ORANGE, 0f);
                    box(pose, buf, light, -1.8f, 14.6f, 9.4f, 1.8f, 15.6f, 14.6f, BLACK, 0f);
                    box(pose, buf, light, -1.8f, 15.3f, 7.8f, 1.8f, 16.6f, 9.6f, BLACK, 0f);
                    box(pose, buf, light, -1.8f, 15.3f, 14.4f, 1.8f, 16.6f, 16.2f, BLACK, 0f);
                    box(pose, buf, light, -3.5f, 18.8f, -8f, 3.5f, 20.8f, 7f, GRAY, 0f);
                    box(pose, buf, light, -3f, 18.5f, -7f, 3f, 18.8f, 6f, BLACK, 0f);
                    box(pose, buf, light, -3.6f, 19.3f, -7.0f, 3.6f, 20.3f, -5.9f, ORANGE, 0f);
                    box(pose, buf, light, -3.6f, 19.3f, -4.7f, 3.6f, 20.3f, -3.6f, ORANGE, 0f);
                    box(pose, buf, light, -3.6f, 19.3f, -2.4000000000000004f, 3.6f, 20.3f, -1.3000000000000003f, ORANGE, 0f);
                    box(pose, buf, light, -3.6f, 19.3f, -0.10000000000000053f, 3.6f, 20.3f, 0.9999999999999996f, ORANGE, 0f);
                    box(pose, buf, light, -3.6f, 19.3f, 2.1999999999999993f, 3.6f, 20.3f, 3.2999999999999994f, ORANGE, 0f);
                    box(pose, buf, light, -3.6f, 19.3f, 4.5f, 3.6f, 20.3f, 5.6f, ORANGE, 0f);
                    box(pose, buf, light, -2.4f, 19.3f, 7f, -1.7f, 20.6f, 12f, GRAY, 0f);
                    box(pose, buf, light, -2.4f, 16f, -13.4f, -1.7f, 20.4f, -12.6f, SILVER, 0f);
                    box(pose, buf, light, 1.7f, 19.3f, 7f, 2.4f, 20.6f, 12f, GRAY, 0f);
                    box(pose, buf, light, 1.7f, 16f, -13.4f, 2.4f, 20.4f, -12.6f, SILVER, 0f);
                    box(pose, buf, light, -2.4f, 15.6f, -13.6f, 2.4f, 17f, -11.6f, GRAY, 0f);
                    box(pose, buf, light, -1.6f, 15f, -12f, 1.6f, 20f, -8f, GRAY, 0f);
                    box(pose, buf, light, -0.9f, 3f, -12.4f, 0.9f, 16f, -10.8f, GRAY, 0.12f);
                    box(pose, buf, light, -0.95f, 6f, -11.37f, 0.95f, 7f, -9.67f, ORANGE, 0.12f);
                    box(pose, buf, light, -0.95f, 8f, -11.61f, 0.95f, 9f, -9.91f, ORANGE, 0.12f);
                    box(pose, buf, light, -0.95f, 10f, -11.85f, 0.95f, 11f, -10.15f, ORANGE, 0.12f);
                    box(pose, buf, light, -0.95f, 12f, -12.09f, 0.95f, 13f, -10.39f, ORANGE, 0.12f);
                    box(pose, buf, light, -7.5f, 2f, -10.5f, 7.5f, 3f, -9.5f, BLACK, 0f);
                    box(pose, buf, light, -8.5f, 1.8f, -10.7f, -5.5f, 3.2f, -9.3f, BLACK, 0f);
                    box(pose, buf, light, 5.5f, 1.8f, -10.7f, 8.5f, 3.2f, -9.3f, BLACK, 0f);
                    box(pose, buf, light, -2.2f, 1f, -11.1f, 2.2f, 3.4f, -8.9f, BLACK, 0f);
                    box(pose, buf, light, -1.2f, 0.8f, -10.6f, 1.2f, 1f, -9.4f, ORANGE, 0f);
                    box(pose, buf, light, -1.3f, 2f, -11.7f, 1.3f, 3f, -11.1f, WHITE, 0f);
                    box(pose, buf, light, -0.8f, 14.8f, 0f, 0.8f, 19f, 1.8f, SILVER, 0f);
                    box(pose, buf, light, -2.5f, 13.8f, -2f, 2.5f, 15f, 4.5f, BLACK, 0f);
                    box(pose, buf, light, -2f, 17.5f, 15.8f, 2f, 18.8f, 16.6f, RED, 0f);
                    box(pose, buf, light, -0.5f, 16f, 14f, 0.5f, 18f, 16f, BLACK, 0f);
                });
    }

    private static void box(PoseStack.Pose p, VertexConsumer b, int light,
                            float x1, float y1, float z1, float x2, float y2, float z2, int color, float slant) {
        float top = slant * (y2 - y1) / 16; // przesuniecie gornej krawedzi w osi z
        x1 /= 16; y1 /= 16; z1 /= 16; x2 /= 16; y2 /= 16; z2 /= 16;
        face(p, b, light, color, 0, -1, 0, x1,y1,z1+top, x1,y1,z2+top, x2,y1,z2+top, x2,y1,z1+top);
        face(p, b, light, color, 0, 1, 0,  x1,y2,z1, x2,y2,z1, x2,y2,z2, x1,y2,z2);
        face(p, b, light, color, 0, 0, -1, x1,y1,z1+top, x2,y1,z1+top, x2,y2,z1, x1,y2,z1);
        face(p, b, light, color, 0, 0, 1,  x1,y1,z2+top, x1,y2,z2, x2,y2,z2, x2,y1,z2+top);
        face(p, b, light, color, -1, 0, 0, x1,y1,z1+top, x1,y2,z1, x1,y2,z2, x1,y1,z2+top);
        face(p, b, light, color, 1, 0, 0,  x2,y1,z1+top, x2,y1,z2+top, x2,y2,z2, x2,y2,z1);
    }

    private static void face(PoseStack.Pose p, VertexConsumer b, int light, int color,
                             float nx, float ny, float nz, float... v) {
        for (int i = 0; i < 12; i += 3) {
            b.addVertex(p, v[i], v[i + 1], v[i + 2]).setColor(color).setUv(0, 0)
             .setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(p, nx, ny, nz);
        }
    }
}
