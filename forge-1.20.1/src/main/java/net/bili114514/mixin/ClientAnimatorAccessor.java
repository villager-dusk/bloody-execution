package net.bili114514.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import yesman.epicfight.api.animation.LivingMotion;
import yesman.epicfight.api.client.animation.ClientAnimator;

@Mixin(value = ClientAnimator.class,remap = false)
public interface ClientAnimatorAccessor {

    @Accessor("currentMotion")
    LivingMotion getCurrentMotion();

    @Accessor("currentMotion")
    void setCurrentMotion(LivingMotion motion);
}