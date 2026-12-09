package net.bili114514.mixin;

import net.bili114514.client.layers.biped.patched.PatchedHeadLessLayer;
import net.bili114514.client.layers.biped.vanilla.HeadLessLayer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.api.client.model.*;
import yesman.epicfight.client.mesh.HumanoidMesh;
import yesman.epicfight.client.renderer.patched.entity.PHumanoidRenderer;
import yesman.epicfight.client.renderer.patched.entity.PatchedLivingEntityRenderer;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;


@Mixin(value = PHumanoidRenderer.class)
public class MixinPHumanoidRenderer<E extends LivingEntity, T extends LivingEntityPatch<E>, M extends HumanoidModel<E>, AM extends HumanoidMesh> {
    @Inject(method = "<init>", at = @At("TAIL"))
    private void addHerobrineEye(MeshProvider<?> mesh, EntityRendererProvider.Context context, EntityType entityType, CallbackInfo ci) {
       // System.err.println("wwdwdawdwdwadawd----------------");
        //ci.cancel();
        PatchedLivingEntityRenderer<?,?,?,?,?> self = (PatchedLivingEntityRenderer<?,?,?,?,?>)(Object)this;
        self.addPatchedLayer(HeadLessLayer.class,new PatchedHeadLessLayer(mesh));
        /*
        self.addPatchedLayer(ArrowLayer.class, new EmptyLayer());
        self.addPatchedLayer(ColorfulStuckArrowLayer.class, new EmptyLayer());

         */
      //  System.err.println(self == null ? "xxxx" : "yyyyy");
        //self.addPatchedLayer();
       // self.addPatchedLayer(GlowingLayer.class, new PlayerMobEpicFightOverlayLayer(mesh));
   //     self.addCustomLayer(new PlayerMobEpicFightOverlayLayer(mesh));
    }
}