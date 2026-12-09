package net.bili114514.mixin;

import net.bili114514.interfaces.InstanceOf114514;
import net.bili114514.utils.MyEntityData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.animal.PolarBear;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraftforge.registries.ForgeRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Mob.class)
public class MobMixin implements InstanceOf114514 {
    private static final MyEntityData.Keys<Mob> DATA = new MyEntityData.Keys<>(Mob.class);


    @Override
    public MyEntityData.Keys<?> getBuxinDataKeys() {
        return DATA;
    }

    @Inject(
            method = "defineSynchedData",
            at = @At("HEAD")
    )
    private void head1(CallbackInfo ci){
        Mob mob = (Mob) (Object)this;
        DATA.defineDefaults(mob.getEntityData());
    }

    @Inject(
            method = "addAdditionalSaveData",
            at = @At("HEAD")
    )
    private void head2(CompoundTag pCompound, CallbackInfo ci){
        writeBuxinData(pCompound);
    }

    @Inject(
            method = "readAdditionalSaveData",
            at = @At("HEAD")
    )
    private void head3(CompoundTag pCompound, CallbackInfo ci){
        readBuxinData(pCompound);
    }
/*
    @Inject(method = "getPassengersRidingOffset", at = @At("RETURN"), cancellable = true)
    private void getPassengersRidingOffset(CallbackInfoReturnable<Double> cir) {
        PolarBear bear = (PolarBear)(Object)this;
        cir.setReturnValue(bear.getBbHeight() - 0.35D);
    }

 */
    @Inject(method = "tick", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        Mob self = (Mob) (Object)this;
        spawnBloodEffectsOnUpdateTick(self,3);
    }
}
