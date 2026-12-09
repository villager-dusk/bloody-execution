package net.bili114514.client.gui.epicfight;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Matrix4f;
import net.bili114514.gameaseet.parents.HeadLessUnderAttackAnimations;
import net.bili114514.my_method.AnimationPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.fml.ModList;
import org.jetbrains.annotations.Nullable;
import yesman.epicfight.api.animation.types.LongHitAnimation;
import yesman.epicfight.client.gui.EntityIndicator;
import yesman.epicfight.client.renderer.EpicFightRenderTypes;
import yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

public class ExecutableIndicator extends EntityIndicator {
    @Override
    public void drawIndicator(LivingEntity entityIn, @javax.annotation.Nullable LivingEntityPatch<?> entitypatch, LocalPlayerPatch playerpatch, PoseStack matStackIn, MultiBufferSource bufferIn, float partialTicks) {
        Matrix4f mvMatrix = super.getMVMatrix(matStackIn, entityIn, 0.0F, entityIn.getBbHeight() + 0.25F, 0.0F, true, partialTicks);
        VertexConsumer lockedOnVertexConsumer = bufferIn.getBuffer(EpicFightRenderTypes.entityIndicator(new ResourceLocation("bloody_execution:textures/gui/sign/executable.png")));

        float num = 0.5f;
        float num2 = 0.225f;
        float lockSize = entityIn.getBbHeight() * num2;
        float lockX = -lockSize * num;//居中
        float lockY = -(entityIn.getBbHeight() * num) - entityIn.getBbHeight() * 0.25f;

        this.drawTexturedModalRect2DPlane(
                mvMatrix,
                lockedOnVertexConsumer,
                lockX, lockY,
                lockX + lockSize, lockY + lockSize,
                0, 0,
                224,224
        );
    }

    @Override
    public boolean shouldDraw(LivingEntity entityIn, @Nullable LivingEntityPatch<?> livingEntityPatch, LocalPlayerPatch playerpatch) {
        if (livingEntityPatch == null) return false;

        LivingEntity entity = livingEntityPatch.getOriginal();
        LocalPlayer localPlayer = playerpatch.getOriginal();

        if (entity == null || localPlayer == null) return false;
        if (entity == localPlayer) return false;
        if (entity.getPersistentData().getBoolean("isfuck")) return false;

        if (localPlayer.distanceTo(entity) > 24) return false;

        boolean lowHealth = entity.getHealth() < entity.getMaxHealth() * 0.3f;

        return lowHealth && !ModList.get().isLoaded("buxin") && !(AnimationPlayer.getAnimation(entity) instanceof HeadLessUnderAttackAnimations);
    }
}
