package net.bili114514.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import yesman.epicfight.api.animation.Animator;
import yesman.epicfight.api.animation.LivingMotion;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.client.animation.ClientAnimator;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

import java.util.Map;

@Mixin(value = Animator.class,remap = false)
public interface AnimatorAccessor {
    @Accessor("entitypatch")
    LivingEntityPatch<?> livingEntityPatch();

    @Accessor("livingAnimations")
    Map<LivingMotion, StaticAnimation> livingAnimations();
}
