package net.bili114514.client.layers.biped.vanilla;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.bili114514.interfaces.InstanceOf114514;
import net.bili114514.my_method.AnimationPlayer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class HeadLessLayer<T extends LivingEntity, M extends EntityModel<T>> extends RenderLayer<T, M> {
	public HeadLessLayer(RenderLayerParent<T, M> renderer) {
		super(renderer);
	}

	private final ResourceLocation HEADLESS_TEXTURE = new ResourceLocation("bloody_execution:textures/layers/headless.png");

	@Override
	public void render(PoseStack p_116983_, MultiBufferSource p_116984_, int p_116985_, T entity, float p_116987_, float p_116988_, float p_116989_, float p_116990_, float p_116991_, float p_116992_) {
		if(AnimationPlayer.isHumanoid(entity)) {
			if(!(entity instanceof InstanceOf114514 instanceOf114514)) return;
			if(!instanceOf114514.shouldHideHead()) return;;
			VertexConsumer $$10 = p_116984_.getBuffer(RenderType.entityCutoutNoCull(HEADLESS_TEXTURE));
			this.getParentModel().renderToBuffer(p_116983_, $$10, p_116985_ , OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
		}
	}
}