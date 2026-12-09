package net.bili114514.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.bili114514.client.layers.biped.vanilla.BloodyLayer;
import net.bili114514.entity.EntityForHeadLessEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class EntityForHeadLessEntityRenderer extends HumanoidMobRenderer<EntityForHeadLessEntity, PlayerModel<EntityForHeadLessEntity>>{
    private ResourceLocation lastTexture = new ResourceLocation("");

    public EntityForHeadLessEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new PlayerModel(context.bakeLayer(ModelLayers.PLAYER), false), 0.5F);
        this.addLayer(new HumanoidArmorLayer(this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)),context.getModelManager()));
        this.addLayer(new BloodyLayer(this));
    }

    @Override
    public void render(EntityForHeadLessEntity entity, float yaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int light) {
        ModelPart[] bodyParts = {
                this.model.body, this.model.jacket,
                this.model.leftArm, this.model.leftLeg,
                this.model.leftPants, this.model.leftSleeve,
                this.model.rightArm, this.model.rightLeg,
                this.model.rightPants,this.model.rightSleeve
        };
        for (ModelPart part : bodyParts) {
            part.visible = false;
        }
        this.model.head.visible = true;
        this.model.hat.visible = true;

        poseStack.pushPose();

        if(!entity.onGround) {
            float age = entity.tickCount + partialTicks;
            float rotX = age * 15f;   // X轴旋转速度
            float rotY = age * 10f;   // Y轴旋转速度
            float rotZ = age * 5f;

            // 在实体位置旋转
            poseStack.translate(0, entity.getBbHeight() / 2, 0);
            poseStack.mulPose(Axis.XP.rotationDegrees(rotX));
            poseStack.mulPose(Axis.YP.rotationDegrees(rotY));
            poseStack.mulPose(Axis.ZP.rotationDegrees(rotZ));
            poseStack.translate(0, -entity.getBbHeight() / 2, 0);
        }

        poseStack.translate(0, -1.5, 0);

        super.render(entity, yaw, partialTicks, poseStack, buffer, light);

        poseStack.popPose();

        if(entity.getOwnerForHeadLess() != -1) {
            if (entity.getOwnerForHeadLess() == -1)
                lastTexture = new ResourceLocation("textures/entity/player/wide/steve.png");
            Entity owner = entity.level().getEntity(entity.getOwnerForHeadLess());
            if (!(owner instanceof LivingEntity))
                lastTexture = new ResourceLocation("textures/entity/player/wide/steve.png");
            EntityRenderer<? super LivingEntity> renderer = null;
            if (owner != null) {
                renderer = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(owner);
            }
            if (owner instanceof LivingEntity livingEntity) {
                lastTexture = renderer.getTextureLocation(livingEntity);
            }
        }
    }

    @Override
    public ResourceLocation getTextureLocation(EntityForHeadLessEntity pEntity) {
        /*
        if(pEntity.getOwnerForHeadLess() == -1)
            return new ResourceLocation("minecraft", "textures/entity/steve.png");
        Entity owner = pEntity.level().getEntity(pEntity.getOwnerForHeadLess());
        if(!(owner instanceof LivingEntity livingEntity))
            return new ResourceLocation("minecraft", "textures/entity/steve.png");
        EntityRenderer<? super LivingEntity> renderer = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(owner);
        return renderer.getTextureLocation(livingEntity);

         */
        return lastTexture;
    }
}