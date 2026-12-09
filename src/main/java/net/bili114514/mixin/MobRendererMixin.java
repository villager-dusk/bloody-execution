package net.bili114514.mixin;

import net.bili114514.client.layers.biped.vanilla.HeadLessLayer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MobRenderer.class)
public class MobRendererMixin {
    @Inject(
            method = "<init>",
            at = @At("TAIL")
    )
    private void glowingEyes(EntityRendererProvider.Context p_174304_, EntityModel p_174305_, float p_174306_, CallbackInfo ci){
        MobRenderer<?,?> mobRenderer = (MobRenderer<?,?>) (Object)this;
        mobRenderer.addLayer(new HeadLessLayer(mobRenderer));
    }
}
