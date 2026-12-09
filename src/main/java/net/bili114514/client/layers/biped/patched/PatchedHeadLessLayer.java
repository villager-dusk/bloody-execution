//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.bili114514.client.layers.biped.patched;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.bili114514.interfaces.InstanceOf114514;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import yesman.epicfight.api.client.model.AnimatedMesh;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.client.renderer.EpicFightRenderTypes;
import yesman.epicfight.client.renderer.patched.layer.PatchedLayer;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

@OnlyIn(Dist.CLIENT)
public class PatchedHeadLessLayer<E extends LivingEntity, T extends LivingEntityPatch<E>, M extends EntityModel<E>, AM extends AnimatedMesh> extends PatchedLayer<E, T, M, RenderLayer<E, M>, AM> {
	private final ResourceLocation HEADLESS_TEXTURE = new ResourceLocation("bloody_execution:textures/layers/headless.png");
	protected AnimatedMesh slimMesh;

	public PatchedHeadLessLayer(AM normalMesh, AM slimMesh) {
		super(normalMesh);
		this.slimMesh = slimMesh;
	}

	protected void renderLayer(T entitypatch, E entityliving, RenderLayer<E, M> vanillaLayer, PoseStack postStack, MultiBufferSource buffer, int packedLightIn, OpenMatrix4f[] poses, float bob, float yRot, float xRot, float partialTicks) {
		if(!(entityliving instanceof InstanceOf114514 instanceOf114514)) return;
		if(!instanceOf114514.shouldHideHead()) return;;
		RenderType renderType = EpicFightRenderTypes.triangles(RenderType.entityCutoutNoCull(HEADLESS_TEXTURE));
		VertexConsumer ivertexbuilder = buffer.getBuffer(renderType);
		this.mesh.drawModelWithPose(postStack, ivertexbuilder, packedLightIn, 1.0F, 1.0F, 1.0F, 1.0F, OverlayTexture.NO_OVERLAY, entitypatch.getArmature(), poses);
	}
}
