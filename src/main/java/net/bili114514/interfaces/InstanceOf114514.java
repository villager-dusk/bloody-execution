package net.bili114514.interfaces;

import com.cravencraft.bloodybits.config.CommonConfig;
import com.cravencraft.bloodybits.entity.custom.BloodChunkEntity;
import com.cravencraft.bloodybits.entity.custom.BloodSprayEntity;
import com.cravencraft.bloodybits.network.BloodyBitsPacketHandler;
import com.cravencraft.bloodybits.network.messages.EntityMessage;
import com.cravencraft.bloodybits.registries.EntityRegistry;
import com.cravencraft.bloodybits.sounds.BloodyBitsSounds;
import com.cravencraft.bloodybits.utils.BloodyBitsUtils;
import net.bili114514.entity.EntityForHeadLessEntity;
import net.bili114514.init.MyEntities;
import net.bili114514.my_method.AnimationPlayer;
import net.bili114514.utils.MyEntityData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.network.PacketDistributor;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.client.model.Meshes;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

import java.util.Random;


public interface InstanceOf114514 {
    MyEntityData.Keys<?> getBuxinDataKeys();

    default Random random(){
        return new Random();
    }

    default SynchedEntityData getData() {
        return ((LivingEntity)this).getEntityData();
    }


    default void setOwnerForHeadLess(int id){
        this.getData().set(this.getBuxinDataKeys().OWNER_FOR_HEAD_LESS,id);
    }


    default int getOwnerForHeadLess(){
        return (Integer)this.getData().get(this.getBuxinDataKeys().OWNER_FOR_HEAD_LESS);
    }

    default int getTotalArrowCount() {
        return ((LivingEntity)this).getArrowCount();
    }

    default void setShouldHideHead(boolean hidden) {
        this.getData().set(this.getBuxinDataKeys().SHOULD_HIDE_HEAD, hidden);

        if (hidden) {
            LivingEntity entity = (LivingEntity) this;
            EntityForHeadLessEntity entityForHeadLessEntity = new EntityForHeadLessEntity(MyEntities.ENTITY_FOR_HEAD_LESS_ENTITY.get(),entity.getLevel());
            entityForHeadLessEntity.create(entity);
            AnimationPlayer.play_sound(entity,"epicfight:entity.hit.blade" + (random().nextBoolean() ? "_rush_last" : ""),2,1);
            entity.playSound(BloodyBitsSounds.BODY_EXPLOSION.get(), 3f, 1.0F / (entity.getRandom().nextFloat() * 0.2F + 0.9F));
            createBloodExplosion();
        }
    }

    default boolean shouldHideHead() {
        return this.getData().get(this.getBuxinDataKeys().SHOULD_HIDE_HEAD);
        //return true;
    }

    default void setHeadVisible(boolean hidden) {
        setShouldHideHead(hidden);
    }

    default void writeBuxinData(CompoundTag tag) {
        MyEntityData.write(tag, this.getData(), this.getBuxinDataKeys());
    }

    default void readBuxinData(CompoundTag tag) {
        MyEntityData.read(tag, this.getData(), this.getBuxinDataKeys());
    }

    default boolean checkBuxinSpawnRules(LevelAccessor level, MobSpawnType reason) {
        return MyEntityData.checkSpawnRules(level, ((LivingEntity)this).blockPosition());
    }

    default void createBloodSprayOnHeadForHead(LivingEntity entity,LivingEntity sourceEntity,int damageCount) {
        int maxDamage = Math.min(20, damageCount);
        LivingEntityPatch<?> patch = EpicFightCapabilities.getEntityPatch(entity,LivingEntityPatch.class);
        for(int i = 0; i < maxDamage; ++i) {
            if (BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.size() >= CommonConfig.maxSpatters()) {
                BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.get(0).discard();
                BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.remove(0);
            }
            BloodSprayEntity bloodSprayEntity = new BloodSprayEntity(EntityRegistry.BLOOD_SPRAY.get(), entity, entity.level);
            BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.add(bloodSprayEntity);

            bloodSprayEntity.setPos(new Vec3(entity.getX(),entity.getY(),entity.getZ()));

            Vec3 sourceAngle = sourceEntity != null ? sourceEntity.getLookAngle() : entity.getLookAngle();

            double xAngle = sourceAngle.x + Math.random() * Math.random();
            double yAngle = -sourceAngle.y + Math.random();
            double zAngle = sourceAngle.z + Math.random() * Math.random();
            double adjustedDamage = (double)maxDamage * 0.1;
            xAngle = xAngle > 0.0 ? xAngle - Math.random() : xAngle + Math.random() - adjustedDamage;
            zAngle = zAngle > 0.0 ? zAngle - Math.random() : zAngle + Math.random() - adjustedDamage;
            bloodSprayEntity.setDeltaMovement(xAngle * 0.175, yAngle * 0.3, zAngle * 0.175);
            entity.level.addFreshEntity(bloodSprayEntity);
            BloodyBitsPacketHandler.INSTANCE.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> bloodSprayEntity), new EntityMessage(bloodSprayEntity.getId(), entity.getId()));
        }
    }

    default void createBloodSprayOnHead(LivingEntity entity,LivingEntity sourceEntity,int damageCount) {
        int maxDamage = Math.min(20, damageCount);
        LivingEntityPatch<?> patch = EpicFightCapabilities.getEntityPatch(entity,LivingEntityPatch.class);
        for(int i = 0; i < maxDamage; ++i) {
            if (BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.size() >= CommonConfig.maxSpatters()) {
                BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.get(0).discard();
                BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.remove(0);
            }
            BloodSprayEntity bloodSprayEntity = new BloodSprayEntity(EntityRegistry.BLOOD_SPRAY.get(), entity, entity.level);
            BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.add(bloodSprayEntity);

            if(patch != null) {
                Joint joint = patch.getArmature().searchJointByName("Head");
                if (joint != null) {
                    bloodSprayEntity.setPos(AnimationPlayer.getJointPosition(entity, new Vec3f(0, 0, 0), joint, 0, 0));
                }
            } else {
                bloodSprayEntity.setPos(entity.getEyePosition());
            }

            Vec3 sourceAngle = sourceEntity != null ? sourceEntity.getLookAngle() : entity.getLookAngle();

            double xAngle = sourceAngle.x + Math.random() * Math.random() * 2.5;
            double yAngle = -sourceAngle.y + Math.random() * random().nextDouble(1.25d);
            double zAngle = sourceAngle.z + Math.random() * Math.random() * 2.5;
            double adjustedDamage = (double)maxDamage * 0.1;
            xAngle = xAngle > 0.0 ? xAngle - Math.random() : xAngle + Math.random() - adjustedDamage;
            zAngle = zAngle > 0.0 ? zAngle - Math.random() : zAngle + Math.random() - adjustedDamage;
            bloodSprayEntity.setDeltaMovement(xAngle * 0.175, yAngle * 0.3, zAngle * 0.175);
            entity.level.addFreshEntity(bloodSprayEntity);
            BloodyBitsPacketHandler.INSTANCE.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> bloodSprayEntity), new EntityMessage(bloodSprayEntity.getId(), entity.getId()));
        }
    }
/*
try {
    Method method = EntityRenderer.class.getMethod("getTextureLocation", Entity.class);
    method.setAccessible(true);
    ResourceLocation texture = (ResourceLocation) method.invoke(renderer, entity);
} catch (Exception e) {
    texture = new ResourceLocation("minecraft", "textures/entity/steve.png");
}
 */
    default void spawnBloodEffectsOnUpdateTick(LivingEntity entity, int count) {
        if (!(entity instanceof InstanceOf114514 instance)) return;
        if (!instance.shouldHideHead()) return;

        DamageSource lastSource = entity.getLastDamageSource();

        if (lastSource == null) return;
        Entity direct = lastSource.getDirectEntity();
        Entity indirect = lastSource.getEntity();
        Entity sourceEntity = direct instanceof LivingEntity ? direct : (indirect instanceof LivingEntity ? indirect : null);

        if (sourceEntity == null) return;

        createBloodSprayOnHead(entity, (LivingEntity) sourceEntity, count);
    }

    default void spawnBloodEffectsOnUpdateTickForHead(LivingEntity entity, int count) {
        if (!(entity instanceof InstanceOf114514)) return;

        DamageSource lastSource = entity.getLastDamageSource();

        if (lastSource == null) return;

        Entity direct = lastSource.getDirectEntity();
        Entity indirect = lastSource.getEntity();
        Entity sourceEntity = direct instanceof LivingEntity ? direct : (indirect instanceof LivingEntity ? indirect : null);

        if (sourceEntity == null) return;

        createBloodSprayOnHeadForHead(entity, (LivingEntity) sourceEntity, count);
    }

    private void createBloodExplosion() {
        LivingEntity livingEntity = (LivingEntity) this;
        int maxBloodChunks = (int)Math.min(20.0, livingEntity.getBoundingBox().getSize() * 10.0);
        String ownerName = this.toString().contains("Player") ? "player" : livingEntity.getEncodeId();

        for(int i = 0; i < maxBloodChunks; ++i) {
            if (BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.size() >= CommonConfig.maxSpatters()) {
                ((BloodSprayEntity)BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.get(0)).discard();
                BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.remove(0);
            }

            BloodSprayEntity bloodSprayEntity = new BloodSprayEntity(EntityRegistry.BLOOD_SPRAY.get(), livingEntity, livingEntity.level);
            BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.add(bloodSprayEntity);
            double xAngle = BloodyBitsUtils.getRandomAngle(0.5);
            double yAngle = BloodyBitsUtils.getRandomAngle(0.5);
            double zAngle = BloodyBitsUtils.getRandomAngle(0.5);
            bloodSprayEntity.setDeltaMovement(xAngle, yAngle, zAngle);
            livingEntity.level.addFreshEntity(bloodSprayEntity);
            BloodyBitsPacketHandler.INSTANCE.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> {
                return bloodSprayEntity;
            }), new EntityMessage(bloodSprayEntity.getId(), livingEntity.getId()));
            if (CommonConfig.showBloodChunks()) {
                if (BloodyBitsUtils.BLOOD_CHUNK_ENTITIES.size() >= CommonConfig.maxChunks()) {
                    ((BloodChunkEntity)BloodyBitsUtils.BLOOD_CHUNK_ENTITIES.get(0)).discard();
                    BloodyBitsUtils.BLOOD_CHUNK_ENTITIES.remove(0);
                }

                BloodChunkEntity bloodChunkEntity = new BloodChunkEntity(EntityRegistry.BLOOD_CHUNK.get(), livingEntity, livingEntity.level, 0.0F);
                BloodyBitsUtils.BLOOD_CHUNK_ENTITIES.add(bloodChunkEntity);
                bloodChunkEntity.setDeltaMovement(xAngle, yAngle, zAngle);
                livingEntity.level.addFreshEntity(bloodChunkEntity);
                BloodyBitsPacketHandler.INSTANCE.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> {
                    return bloodChunkEntity;
                }), new EntityMessage(bloodChunkEntity.getId(), livingEntity.getId()));
            }
        }

        float volume = (float)CommonConfig.bloodExplosionVolume();
        if (CommonConfig.solidEntities().contains(ownerName)) {
            livingEntity.playSound(SoundEvents.BONE_BLOCK_BREAK, volume, 1.0F / (new Random().nextFloat() * 0.2F + 0.9F));
        } else {
            livingEntity.playSound(BloodyBitsSounds.BODY_EXPLOSION.get(), volume, 1.0F / (new Random().nextFloat() * 0.2F + 0.9F));
        }

    }
}
