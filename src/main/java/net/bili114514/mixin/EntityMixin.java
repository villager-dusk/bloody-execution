package net.bili114514.mixin;

import com.cravencraft.bloodybits.entity.custom.BloodSprayEntity;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Inject(
            method = "isInWaterOrRain",
            at = @At("RETURN"),
            cancellable = true
    )
    private void blood(CallbackInfoReturnable<Boolean> cir){
        Entity entity0 = (Entity) (Object) this;
        if(entity0 instanceof BloodSprayEntity){
            cir.setReturnValue(true);
        }
    }
}