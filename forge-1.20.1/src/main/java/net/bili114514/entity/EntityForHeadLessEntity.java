package net.bili114514.entity;

import net.bili114514.entity.parents.MyPathFinderMob;
import net.bili114514.init.MyEntities;
import net.bili114514.my_method.AnimationPlayer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.network.PlayMessages;
import org.jetbrains.annotations.Nullable;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

public class EntityForHeadLessEntity extends MyPathFinderMob {
    private final ItemStack stack = new ItemStack(Items.BONE);

    public EntityForHeadLessEntity(EntityType<? extends MyPathFinderMob> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        xpReward = 0;
        setNoGravity(false);
        setPersistenceRequired();
    }

    public void create(LivingEntity sourceEntity) {
        if (!(sourceEntity.level() instanceof ServerLevel serverLevel)) return;
        this.hurt(this.level.damageSources.mobAttack(sourceEntity),1f);
        EntityForHeadLessEntity entity = new EntityForHeadLessEntity(
                MyEntities.ENTITY_FOR_HEAD_LESS_ENTITY.get(),
                serverLevel
        );
        Vec3 spawnPos;
        Joint headJoint = AnimationPlayer.getHeadJoint(EpicFightCapabilities.getEntityPatch(sourceEntity, LivingEntityPatch.class));
        spawnPos = headJoint != null ? AnimationPlayer.getJointPosition(sourceEntity, new Vec3f(0, 0, 0), headJoint, 0, 0) : sourceEntity.getEyePosition();
        entity.setPos(spawnPos);

        entity.copyData(sourceEntity);
        entity.setOwnerForHeadLess(sourceEntity.getId());

        float yRot = sourceEntity.getYRot();

        boolean left = sourceEntity.getRandom().nextBoolean();
        float offsetAngle = left ? 135f : -135f;
        float launchYaw = yRot + offsetAngle;

        double rad = Math.toRadians(launchYaw);
        double mx = -Math.sin(rad);
        double mz = Math.cos(rad);

        double horizontalSpeed = 0.25 + random().nextDouble(0.3d);//初速度
        double verticalSpeed = 0.4;// 向上抛一点再落下

        entity.setDeltaMovement(mx * horizontalSpeed, verticalSpeed, mz * horizontalSpeed);

        serverLevel.addFreshEntity(entity);
    }

    public void copyEquipment(LivingEntity source) {
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if(slot != EquipmentSlot.HEAD)
                continue;
            ItemStack stack = source.getItemBySlot(slot);
            if (!stack.isEmpty() && stack.getItem() instanceof ArmorItem) {
                this.setItemSlot(slot, stack.copy());
            }
        }
    }

    public void copyData(LivingEntity source){
        copyEquipment(source);
        joinSameTeam(source);
    }

    public void joinSameTeam(LivingEntity source){
        if(source.getTeam() == null) return;
        String teamName = source.getTeam().getName();
        AnimationPlayer.entity_use_command(this,"/team join " + teamName);
    }

    public EntityForHeadLessEntity(PlayMessages.SpawnEntity spawnEntity, Level level) {
        super(MyEntities.ENTITY_FOR_HEAD_LESS_ENTITY.get(), level);
    }

    @Override
    public boolean canBeSeenAsEnemy() {
        return false;
    }

    @Override
    public boolean hurt(DamageSource pSource, float pAmount) {
        return this.tickCount <= 10 && super.hurt(pSource, pAmount);
    }

    @Override
    public void tick() {
        super.tick();
        if(this.getOwnerForHeadLess() == -1 && this.tickCount > 20 || this.tickCount > 105){
            this.discard();
        }
    }

    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor pLevel, DifficultyInstance pDifficulty, MobSpawnType pReason, @Nullable SpawnGroupData pSpawnData, @Nullable CompoundTag pDataTag) {
        this.hurt(this.level.damageSources().mobAttack(this),2f);
        return super.finalizeSpawn(pLevel, pDifficulty, pReason, pSpawnData, pDataTag);
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }

    public static AttributeSupplier.Builder createAttributes() {
        AttributeSupplier.Builder builder = Mob.createMobAttributes();
        builder = builder.add(Attributes.MOVEMENT_SPEED, 0);
        builder = builder.add(Attributes.MAX_HEALTH, 5);
        return builder;
    }
}
