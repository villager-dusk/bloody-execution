package net.bili114514.mixin;

import net.bili114514.client.layers.biped.vanilla.HeadLessLayer;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerRenderer.class)
public class PlayerRendererMixin {
    @Inject(
            method = "<init>",
            at = @At("TAIL")
    )
    private void glowingEyes(EntityRendererProvider.Context p_174557_, boolean p_174558_, CallbackInfo ci){
        PlayerRenderer playerRenderer = (PlayerRenderer) (Object)this;
        playerRenderer.addLayer(new HeadLessLayer<>(playerRenderer));
    }
}
