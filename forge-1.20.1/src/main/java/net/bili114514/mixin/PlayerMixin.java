package net.bili114514.mixin;

import net.bili114514.interfaces.InstanceOf114514;
import net.bili114514.utils.MyEntityData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.ForgeMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.UUID;

@Mixin(Player.class)
public abstract class PlayerMixin implements InstanceOf114514 {
    private static final MyEntityData.Keys<Player> DATA = new MyEntityData.Keys<>(Player.class);

    @Override
    public MyEntityData.Keys<?> getBuxinDataKeys() {
        return DATA;
    }

    @Inject(
            method = "defineSynchedData",
            at = @At("HEAD")
    )
    private void head1(CallbackInfo ci){
        Player player = (Player) (Object)this;
        DATA.defineDefaults(player.getEntityData());
    }

    @Inject(
            method = "addAdditionalSaveData",
            at = @At("HEAD")
    )
    private void head2(CompoundTag pCompound, CallbackInfo ci){
        Player player = (Player) (Object)this;
        writeBuxinData(pCompound);
    }

    @Inject(
            method = "readAdditionalSaveData",
            at = @At("HEAD")
    )
    private void head3(CompoundTag pCompound, CallbackInfo ci){
        Player player = (Player) (Object)this;
        readBuxinData(pCompound);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        Player self = (Player) (Object)this;
        spawnBloodEffectsOnUpdateTick(self,3);
    }
}