package net.bili114514.mixin;

import net.bili114514.client.gui.epicfight.ExecutableIndicator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.client.gui.EntityIndicator;

@Mixin(value = EntityIndicator.class,remap = false)
public class EntityIndicatorMixin {
    @Inject(
            method = "init",
            at = @At("HEAD")
    )
    private static void locked_on(CallbackInfo ci){
        new ExecutableIndicator();
    }
}
