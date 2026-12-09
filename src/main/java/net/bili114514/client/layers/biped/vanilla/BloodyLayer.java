package net.bili114514.client.layers.biped.vanilla;

import com.mojang.blaze3d.vertex.PoseStack;
import net.bili114514.BloodyExecutionMod;
import net.bili114514.entity.EntityForHeadLessEntity;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class BloodyLayer extends RenderLayer<EntityForHeadLessEntity, PlayerModel<EntityForHeadLessEntity>> {
    private static final ResourceLocation TEX = new ResourceLocation(BloodyExecutionMod.MOD_ID, "textures/layers/blood.png");

    public BloodyLayer(RenderLayerParent<EntityForHeadLessEntity, PlayerModel<EntityForHeadLessEntity>> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack pose, MultiBufferSource buf, int light, EntityForHeadLessEntity e, float limbSwing, float limbSwingAmount, float partialTick, float age, float headYaw, float headPitch) {
        var model = this.getParentModel();
        var vc = buf.getBuffer(RenderType.entityCutoutNoCull(TEX));
        model.renderToBuffer(pose, vc, light, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
    }
}