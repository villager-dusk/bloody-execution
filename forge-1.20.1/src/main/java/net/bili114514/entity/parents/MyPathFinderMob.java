package net.bili114514.entity.parents;

import net.bili114514.interfaces.InstanceOf114514;
import net.bili114514.utils.MyEntityData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class MyPathFinderMob extends PathfinderMob implements InstanceOf114514 {
    private static final MyEntityData.Keys<MyPathFinderMob> DATA = new MyEntityData.Keys<>(MyPathFinderMob.class);

    protected MyPathFinderMob(EntityType<? extends MyPathFinderMob> type, Level level) {
        super(type, level);
    }

    @Override
    public MyEntityData.Keys<?> getBuxinDataKeys() {
        return DATA;
    }

    @Override
    public boolean checkSpawnRules(LevelAccessor level, MobSpawnType reason) {
        return checkBuxinSpawnRules(level, reason) && super.checkSpawnRules(level, reason);
    }

    @Override
    public void tick() {
        spawnBloodEffectsOnUpdateTick(this,3);
        super.tick();
    }

    @Override
    public boolean canBeSeenAsEnemy() {
        return !this.isInvulnerable() && this.canBeSeenByAnyone() && !this.shouldHideHead();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        DATA.defineDefaults(this.entityData);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        writeBuxinData(tag);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        readBuxinData(tag);
    }
}