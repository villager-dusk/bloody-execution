package net.bili114514.interfaces;

import com.cravencraft.bloodybits.config.CommonConfig;
import com.cravencraft.bloodybits.entity.BloodSprayEntity;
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
import net.minecraft.world.entity.player.Player;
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
            EntityForHeadLessEntity entityForHeadLessEntity = new EntityForHeadLessEntity(MyEntities.ENTITY_FOR_HEAD_LESS_ENTITY.get(),entity.level());
            entityForHeadLessEntity.create(entity);
            AnimationPlayer.play_sound(entity,"epicfight:entity.hit.blade" + (random().nextBoolean() ? "_rush_last" : ""),2,1);
            entity.playSound(BloodyBitsSounds.BLOOD_SPATTER.get(), 3f, 1.0F / (entity.getRandom().nextFloat() * 0.2F + 0.9F));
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
/*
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

 */

    default void createBloodSpray(LivingEntity entity, DamageSource damageSource, int damageAmount, boolean isBleedingDamage) {
        int maxDamage = Math.min(20, damageAmount);
        if (entity != null && damageSource != null) {
            LivingEntityPatch<?> patch = EpicFightCapabilities.getEntityPatch(entity,LivingEntityPatch.class);
            String entityName = entity instanceof Player ? "player" : entity.getEncodeId();
            entityName = entityName == null ? "" : entityName;
            if (!entity.level().isClientSide() && !CommonConfig.blackListEntities().contains(entityName) && !CommonConfig.blackListDamageSources().contains(damageSource.type().msgId())) {
                for(int i = 0; i < damageAmount; ++i) {
                    BloodSprayEntity bloodSprayEntity;
                    if (BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.size() >= CommonConfig.maxSpatters()) {
                        bloodSprayEntity = (BloodSprayEntity)BloodyBitsUtils.CLIENT_SIDE_BLOOD_SPRAYS.get(0);
                        if (bloodSprayEntity != null) {
                            ((BloodSprayEntity)BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.get(0)).discard();
                            BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.remove(0);
                        }
                    }

                    bloodSprayEntity = new BloodSprayEntity((EntityType)EntityRegistry.BLOOD_SPRAY.get(), entity, entity.level());
                    BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.add(bloodSprayEntity);
                    Vec3 sourceAngle;
                    if (damageSource.getEntity() != null) {
                        sourceAngle = damageSource.getDirectEntity() != null ? damageSource.getDirectEntity().getLookAngle() : damageSource.getEntity().getLookAngle();
                    } else {
                        sourceAngle = entity.getLookAngle();
                    }

                    double xAngle = sourceAngle.x * 0.3 + Math.random() * 0.1;   // 方向减弱，随机减小
                    double yAngle = -sourceAngle.y + Math.random() * random().nextDouble(0.15d);
                    double zAngle = sourceAngle.z * 0.3 + Math.random() * 0.1;
                    double adjustedDamage = (double)maxDamage * 0.1;
                    /*
                    xAngle = xAngle > 0.0 ? xAngle - Math.random() : xAngle + Math.random() - adjustedDamage;
                    zAngle = zAngle > 0.0 ? zAngle - Math.random() : zAngle + Math.random() - adjustedDamage;

                     */

                    if(patch != null) {
                        Joint joint = patch.getArmature().searchJointByName("Head");
                        if (joint != null) {
                            bloodSprayEntity.setPos(AnimationPlayer.getJointPosition(entity, new Vec3f(0, 0, 0), joint, 0, 0));
                        }
                    } else {
                        bloodSprayEntity.setPos(entity.getEyePosition());
                    }
                    bloodSprayEntity.setDeltaMovement(xAngle, yAngle * 0.35, zAngle);
                    entity.level().addFreshEntity(bloodSprayEntity);
                    BloodSprayEntity finalBloodSprayEntity = bloodSprayEntity;
                    BloodyBitsPacketHandler.INSTANCE.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> {
                        return finalBloodSprayEntity;
                    }), new EntityMessage(bloodSprayEntity.getId(), entity.getId()));
                }
            }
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

        //createBloodSprayOnHead(entity, (LivingEntity) sourceEntity, count);
        createBloodSpray(entity,lastSource,count,false);
    }

    private void createBloodExplosion() {
        LivingEntity entity = (LivingEntity) this;
        DamageSource damageSource = entity.getLastDamageSource();
        if(damageSource == null) return;
        String entityName = entity instanceof Player ? "player" : entity.getEncodeId();
        entityName = entityName == null ? "" : entityName;
        if (!entity.level().isClientSide() && !CommonConfig.blackListEntities().contains(entityName) && !CommonConfig.blackListDamageSources().contains(damageSource.type().msgId())) {
            for (int i = 0; i < 10; ++i) {
                BloodSprayEntity bloodSprayEntity;
                if (BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.size() >= CommonConfig.maxSpatters()) {
                    bloodSprayEntity = (BloodSprayEntity) BloodyBitsUtils.CLIENT_SIDE_BLOOD_SPRAYS.get(0);
                    if (bloodSprayEntity != null) {
                        ((BloodSprayEntity) BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.get(0)).discard();
                        BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.remove(0);
                    }
                }

                bloodSprayEntity = new BloodSprayEntity((EntityType) EntityRegistry.BLOOD_SPRAY.get(), entity, entity.level());
                BloodyBitsUtils.BLOOD_SPRAY_ENTITIES.add(bloodSprayEntity);
                Vec3 sourceAngle;
                if (damageSource.getEntity() != null) {
                    sourceAngle = damageSource.getDirectEntity() != null ? damageSource.getDirectEntity().getLookAngle() : damageSource.getEntity().getLookAngle();
                } else {
                    sourceAngle = entity.getLookAngle();
                }

                double xAngle = sourceAngle.x;
                double yAngle = -sourceAngle.y + Math.random();
                double zAngle = sourceAngle.z;
                double adjustedDamage = (double) 10 * CommonConfig.bloodSprayDistance();
                xAngle = xAngle > 0.0 ? xAngle - Math.random() : xAngle + Math.random();
                zAngle = zAngle > 0.0 ? zAngle - Math.random() : zAngle + Math.random();
                xAngle *= adjustedDamage;
                zAngle *= adjustedDamage;
                bloodSprayEntity.setDeltaMovement(xAngle, yAngle * 0.35, zAngle);
                entity.level().addFreshEntity(bloodSprayEntity);
                BloodSprayEntity finalBloodSprayEntity = bloodSprayEntity;
                BloodyBitsPacketHandler.INSTANCE.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> {
                    return finalBloodSprayEntity;
                }), new EntityMessage(bloodSprayEntity.getId(), entity.getId()));
            }
        }
    }
}
