package pl.koks.kukirin.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.koks.kukirin.KoksKukirin;

@Mixin(AvatarRenderer.class)
public class AvatarRendererMixin {
    // Siedzaca poza gracza - tylko wyglad, ruch i hitbox bez zmian
    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
            at = @At("TAIL"))
    private void kokskukirin$sit(Avatar entity, AvatarRenderState state, float partialTick, CallbackInfo ci) {
        if (KoksKukirin.riding && entity == Minecraft.getInstance().player) state.isPassenger = true;
    }
}
