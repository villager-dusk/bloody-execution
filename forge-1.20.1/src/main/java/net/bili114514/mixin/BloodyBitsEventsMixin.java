package net.bili114514.mixin;

import com.cravencraft.bloodybits.events.BloodyBitsEvents;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BloodyBitsEvents.class)
public class BloodyBitsEventsMixin {
    @Inject(
            method = "bloodOnEntityDamage",
            at = @At("HEAD"),
            cancellable = true,
            remap = false
    )
    private static void hide(LivingDamageEvent event, CallbackInfo ci){
        ci.cancel();
    }
}
