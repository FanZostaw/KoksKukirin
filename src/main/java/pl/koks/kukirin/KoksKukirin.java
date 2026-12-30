package pl.koks.kukirin;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;

public class KoksKukirin implements ClientModInitializer {
    public static boolean riding = false;
    private static double speed = 0;
    private static KeyMapping toggle;

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath("kokskukirin", path);
    }

    @Override
    @SuppressWarnings("unchecked")
    public void onInitializeClient() {
        toggle = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.kokskukirin.toggle", InputConstants.Type.KEYSYM, InputConstants.KEY_EQUALS,
                KeyMapping.Category.register(id("main"))));

        // Jesli kukirin i wyrzucanie sa na tym samym klawiszu, nie wyrzucaj przedmiotu
        ClientTickEvents.START_CLIENT_TICK.register(mc -> {
            if (mc.options.keyDrop.same(toggle)) {
                while (mc.options.keyDrop.consumeClick()) { }
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (toggle.consumeClick()) riding = !riding;
            if (mc.player == null) {
                riding = false;
                speed = 0;
                return;
            }
            double dx = mc.player.getX() - mc.player.xo;
            double dz = mc.player.getZ() - mc.player.zo;
            double now = Math.sqrt(dx * dx + dz * dz) * 20 * 3.6; // km/h
            speed += (now - speed) * 0.3;
        });

        LivingEntityRenderLayerRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
            if (renderer instanceof AvatarRenderer<?> avatar) {
                helper.register(new ScooterLayer((RenderLayerParent<AvatarRenderState, PlayerModel>) (Object) avatar));
            }
        });

        HudElementRegistry.addLast(id("hud"), KoksKukirin::hud);
    }

    private static void hud(GuiGraphicsExtractor g, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        if (!riding || mc.player == null) return;
        int w = g.guiWidth(), h = g.guiHeight();

        if (mc.options.getCameraType().isFirstPerson()) {
            int cx = w / 2, y = h - 75;
            g.fill(cx - 3, y, cx + 3, h - 45, 0xFF222222);          // kolumna
            g.fill(cx - 60, y - 5, cx + 60, y, 0xFF333333);         // kierownica
            g.fill(cx - 72, y - 7, cx - 52, y + 2, 0xFF111111);     // manetki
            g.fill(cx + 52, y - 7, cx + 72, y + 2, 0xFF111111);
            g.fill(cx - 10, y - 9, cx + 10, y + 3, 0xFFFF7A00);     // wyswietlacz
        }

        int shown = (int) Math.round(Math.min(speed, 30));
        int x = w - 90, y = h - 45;
        g.fill(x, y, x + 80, y + 35, 0xAA000000);
        g.centeredText(mc.font, shown + " km/h", x + 40, y + 8, 0xFFFFFFFF);
        g.fill(x + 5, y + 24, x + 75, y + 28, 0xFF444444);
        g.fill(x + 5, y + 24, x + 5 + shown * 70 / 30, y + 28, 0xFFFF7A00);
    }
}
