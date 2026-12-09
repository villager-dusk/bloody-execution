package net.bili114514.utils;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;

public final class MyEntityData {
    public static void write(CompoundTag tag, SynchedEntityData data, Keys<?> keys) {
        tag.putBoolean("ShouldHideHeadModel", (Boolean)data.get(keys.SHOULD_HIDE_HEAD));
        tag.putInt("OwnerForHeadLess", (Integer)data.get(keys.OWNER_FOR_HEAD_LESS));
    }

    public static void read(CompoundTag tag, SynchedEntityData data, Keys<?> keys) {
        if (tag.contains("ShouldHideHeadModel", 1)) {
            data.set(keys.SHOULD_HIDE_HEAD, tag.getBoolean("ShouldHideHeadModel"));
        }

        if (tag.contains("OwnerForHeadLess", 3)) {
            data.set(keys.OWNER_FOR_HEAD_LESS, tag.getInt("OwnerForHeadLess"));
        }
    }

    public static boolean checkSpawnRules(LevelAccessor level, BlockPos pos) {
        return !level.getFluidState(pos).is(FluidTags.WATER) && !level.getFluidState(pos.below()).is(FluidTags.WATER);
    }

    private MyEntityData() {
    }

    public static final class Keys<T extends LivingEntity> {
        public final EntityDataAccessor<Boolean> SHOULD_HIDE_HEAD;
        public final EntityDataAccessor<Integer> OWNER_FOR_HEAD_LESS;

        public Keys(Class<T> clazz) {
            this.SHOULD_HIDE_HEAD = SynchedEntityData.defineId(clazz, EntityDataSerializers.BOOLEAN);
            this.OWNER_FOR_HEAD_LESS = SynchedEntityData.defineId(clazz, EntityDataSerializers.INT);
        }

        public void defineDefaults(SynchedEntityData data) {
            data.define(this.SHOULD_HIDE_HEAD, false);
            data.define(this.OWNER_FOR_HEAD_LESS, -1);
        }
    }
}
