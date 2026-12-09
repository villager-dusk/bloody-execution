package net.bili114514.mixin;

import net.bili114514.interfaces.InstanceOf114514;
import net.bili114514.my_method.AnimationPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.api.animation.Animator;
import yesman.epicfight.api.animation.LivingMotions;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.types.LongHitAnimation;
import yesman.epicfight.api.client.animation.ClientAnimator;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

@Mixin(value = ClientAnimator.class,remap = false)
public class ClientAnimatorMixin {
    @Inject(
            method = "playDeathAnimation",
            at = @At("HEAD"),
            cancellable = true
    )
    private void hide(CallbackInfo ci){
        ci.cancel();
        ClientAnimator clientAnimator = (ClientAnimator)(Object)this;
        AnimatorAccessor animator = (AnimatorAccessor) this;
        ClientAnimatorAccessor clientAnimatorAccessor = (ClientAnimatorAccessor) this;
        if (!clientAnimator.getPlayerFor(null).getAnimation().getProperty(AnimationProperty.ActionAnimationProperty.IS_DEATH_ANIMATION).orElse(false)) {
            if(!(AnimationPlayer.getAnimation(animator.livingEntityPatch()) instanceof LongHitAnimation) || animator.livingEntityPatch().getOriginal() instanceof InstanceOf114514 instanceOf114514 && !instanceOf114514.shouldHideHead()) {
                clientAnimator.playAnimation(animator.livingAnimations().get(LivingMotions.DEATH), 0.0F);
            }
            clientAnimatorAccessor.setCurrentMotion(LivingMotions.DEATH);
        }
    }
}
