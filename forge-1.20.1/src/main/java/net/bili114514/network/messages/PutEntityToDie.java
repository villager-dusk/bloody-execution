package net.bili114514.network.messages;

import com.cravencraft.bloodybits.sounds.BloodyBitsSounds;
import net.bili114514.BloodyExecutionMod;
import net.bili114514.gameaseet.MyAnimations;
import net.bili114514.interfaces.InstanceOf114514;
import net.bili114514.my_method.AnimationPlayer;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.animation.types.HitAnimation;
import yesman.epicfight.api.animation.types.LongHitAnimation;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.capabilities.item.WeaponCategory;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class PutEntityToDie {
	//踢击/处决
	public static void execute(LevelAccessor world, Player entity) {
		if (entity == null || world.isClientSide())
			return;
		entity.getCapability(EpicFightCapabilities.CAPABILITY_ENTITY).ifPresent(EntityPatch -> {
			if (EntityPatch instanceof LivingEntityPatch<?> livingEntityPatch) {
				DynamicAnimation animation = livingEntityPatch.getAnimator().getPlayerFor(null).getAnimation();
				AtomicReference<Double> x = new AtomicReference<>(entity.getX());
				AtomicReference<Double> y = new AtomicReference<>(entity.getY());
				AtomicReference<Double> z = new AtomicReference<>(entity.getZ());
                if (!(animation instanceof LongHitAnimation) && !(animation instanceof HitAnimation)) {
                    {
                        //处决
                        entity.getCapability(EpicFightCapabilities.CAPABILITY_ENTITY).ifPresent(Entitypatch -> {
                            if (Entitypatch instanceof LivingEntityPatch<?> LivingEntityPatch) {
                                WeaponCategory Maincategory = LivingEntityPatch.getHoldingItemCapability(InteractionHand.MAIN_HAND).getWeaponCategory();
                                WeaponCategory Offcategory = LivingEntityPatch.getHoldingItemCapability(InteractionHand.OFF_HAND).getWeaponCategory();
                                final Vec3 _center = new Vec3(x.get(), y.get(), z.get());
                                List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(5 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
                                for (Entity entityiterator : _entfound) {
                                    entityiterator.getCapability(EpicFightCapabilities.CAPABILITY_ENTITY).ifPresent(e_Entitypatch -> {
                                        if (e_Entitypatch instanceof LivingEntityPatch<?> e_LivingEntityPatch && entity.distanceTo(entityiterator) > 0.45) {
                                            //entityiterator.lookAt(EntityAnchorArgument.Anchor.EYES,entity.getEyePosition());
                                            DynamicAnimation e_animation = e_LivingEntityPatch.getAnimator().getPlayerFor(null).getAnimation();
                                            boolean CanPutToDeath = (!(entity.getPersistentData().getBoolean("isfuck"))) && !(entityiterator instanceof ItemEntity) && (!(entityiterator instanceof Projectile)) && ((!(entity == entityiterator)) && (((LivingEntity) entityiterator).getHealth() < ((LivingEntity) entityiterator).getMaxHealth() * 0.3));
                                            if (entity.isCreative() && !(entityiterator instanceof ItemEntity) && (!(entityiterator instanceof Projectile)) && (!(entity.getPersistentData().getBoolean("isfuck"))) && ((!(entity == entityiterator)))) {
                                                CanPutToDeath = true;
                                            }
                                            //-------------------------------------------------------------//

                                            if (entityiterator instanceof LivingEntity && entityiterator != entity && !(entityiterator.getPersistentData().getBoolean("isfuck"))) {
                                                //低于30%
                                                if (CanPutToDeath) {
                                                    if (Maincategory != CapabilityItem.WeaponCategories.FIST && entityiterator.isAlive()) {
                                                        entity.getPersistentData().putBoolean("isfuck", true);
                                                        entity.getPersistentData().putBoolean("YH", true);
                                                        BloodyExecutionMod.queueServerWork(125, () -> {
                                                            entity.getPersistentData().putBoolean("isfuck", false);
                                                            entity.getPersistentData().putBoolean("YH", false);
                                                        });
                                                       entityiterator.teleportTo(entity.getX() + 0.45, entity.getY(), entity.getZ() + 0.45);
                                                        entity.lookAt(EntityAnchorArgument.Anchor.EYES, new Vec3(entityiterator.getX(), entityiterator.getY() + 1.0, entityiterator.getZ()));
                                                        entityiterator.lookAt(EntityAnchorArgument.Anchor.EYES, new Vec3(entity.getX(), entity.getY() + 1.0, entity.getZ()));
                                                        if ((((Maincategory == CapabilityItem.WeaponCategories.SWORD) && entityiterator.isAlive()) || (Maincategory == CapabilityItem.WeaponCategories.DAGGER && Offcategory == CapabilityItem.WeaponCategories.DAGGER)) && entityiterator.isAlive()) {
                                                            if (Offcategory == CapabilityItem.WeaponCategories.SWORD || Offcategory == CapabilityItem.WeaponCategories.DAGGER) {
                                                                //双持武器
                                                                AnimationPlayer.execute_event(entity, entityiterator, MyAnimations.HEADLESS_ATTACK_ONE_HAND_SWORD, MyAnimations.HEADLESS_UNDER_ATTACK_ONE_HAND_SWORD, 160, true, false, true);
                                                                BloodyExecutionMod.queueServerWork(52,() -> {
                                                                    if(entityiterator instanceof InstanceOf114514 instanceOf114514){
                                                                        AnimationPlayer.entity_use_command(entity,"/impactful @s shake 12 4 3");
                                                                        AnimationPlayer.entity_use_command(entityiterator,"/impactful @s shake 12 4 3");
                                                                        instanceOf114514.setShouldHideHead(true);
                                                                        entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                        for (int i = 0; i < 14; i++) {
                                                                            BloodyExecutionMod.queueServerWork(i * 4,() -> {
                                                                                entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                                entityiterator.playSound(BloodyBitsSounds.BLOOD_SPATTER.get(), 3, 1.0F / (entityiterator.random.nextFloat() * 0.2F + 0.9F));
                                                                            });
                                                                        }
                                                                    }
                                                                    if(entityiterator instanceof LivingEntity) {
                                                                        ((LivingEntity) entityiterator).addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 114514, 50, false, false));
                                                                    }
                                                                    entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                });
                                                            } else {
                                                                AnimationPlayer.execute_event(entity, entityiterator, MyAnimations.HEADLESS_ATTACK_ONE_HAND_SWORD, MyAnimations.HEADLESS_UNDER_ATTACK_ONE_HAND_SWORD, 160, true, false, true);
                                                                BloodyExecutionMod.queueServerWork(52,() -> {
                                                                    if(entityiterator instanceof InstanceOf114514 instanceOf114514){
                                                                        AnimationPlayer.entity_use_command(entity,"/impactful @s shake 12 4 3");
                                                                        AnimationPlayer.entity_use_command(entityiterator,"/impactful @s shake 12 4 3");
                                                                        instanceOf114514.setShouldHideHead(true);
                                                                        entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                        for (int i = 0; i < 14; i++) {
                                                                            BloodyExecutionMod.queueServerWork(i * 4,() -> {
                                                                                entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                                entityiterator.playSound(BloodyBitsSounds.BLOOD_SPATTER.get(), 3, 1.0F / (entityiterator.random.nextFloat() * 0.2F + 0.9F));
                                                                            });
                                                                        }
                                                                    } 
                                                                    if(entityiterator instanceof LivingEntity) {
                                                                        ((LivingEntity) entityiterator).addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 114514, 50, false, false));
                                                                    }
                                                                    entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                });
                                                                //单持单手剑
                                                            }
                                                        } else if (((Maincategory == CapabilityItem.WeaponCategories.GREATSWORD) && entityiterator.isAlive())) {
                                                            //大剑
                                                            AnimationPlayer.execute_event(entity, entityiterator, MyAnimations.HEADLESS_ATTACK_ONE_HAND_SWORD, MyAnimations.HEADLESS_UNDER_ATTACK_ONE_HAND_SWORD, 160, true, false, true);
                                                            BloodyExecutionMod.queueServerWork(52,() -> {
                                                                if(entityiterator instanceof InstanceOf114514 instanceOf114514){
                                                                    AnimationPlayer.entity_use_command(entity,"/impactful @s shake 12 4 3");
                                                                    AnimationPlayer.entity_use_command(entityiterator,"/impactful @s shake 12 4 3");
                                                                    instanceOf114514.setShouldHideHead(true);
                                                                    entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                    for (int i = 0; i < 14; i++) {
                                                                        BloodyExecutionMod.queueServerWork(i * 4,() -> {
                                                                            entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                            entityiterator.playSound(BloodyBitsSounds.BLOOD_SPATTER.get(), 3, 1.0F / (entityiterator.random.nextFloat() * 0.2F + 0.9F));
                                                                        });
                                                                    }
                                                                }
                                                                entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                            });
                                                        } else if (((Maincategory == CapabilityItem.WeaponCategories.TACHI) && entityiterator.isAlive()) || ((Maincategory == CapabilityItem.WeaponCategories.LONGSWORD) && entityiterator.isAlive())) {
                                                            if((Offcategory != CapabilityItem.WeaponCategories.TACHI)) {
                                                                //长剑
                                                                AnimationPlayer.execute_event(entity, entityiterator, MyAnimations.HEADLESS_ATTACK_ONE_HAND_SWORD, MyAnimations.HEADLESS_UNDER_ATTACK_ONE_HAND_SWORD, 160, true, false, true);
                                                                BloodyExecutionMod.queueServerWork(52,() -> {
                                                                    if(entityiterator instanceof InstanceOf114514 instanceOf114514){
                                                                        AnimationPlayer.entity_use_command(entity,"/impactful @s shake 12 4 3");
                                                                        AnimationPlayer.entity_use_command(entityiterator,"/impactful @s shake 12 4 3");
                                                                        instanceOf114514.setShouldHideHead(true);
                                                                        entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                        for (int i = 0; i < 14; i++) {
                                                                            BloodyExecutionMod.queueServerWork(i * 4,() -> {
                                                                                entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                                entityiterator.playSound(BloodyBitsSounds.BLOOD_SPATTER.get(), 3, 1.0F / (entityiterator.random.nextFloat() * 0.2F + 0.9F));
                                                                            });
                                                                        }
                                                                    }
                                                                    if(entityiterator instanceof LivingEntity) {
                                                                        ((LivingEntity) entityiterator).addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 114514, 50, false, false));
                                                                    }
                                                                    entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                });
                                                            } else {
                                                                //太刀
                                                                AnimationPlayer.execute_event(entity, entityiterator, MyAnimations.HEADLESS_ATTACK_ONE_HAND_SWORD, MyAnimations.HEADLESS_UNDER_ATTACK_ONE_HAND_SWORD, 160, true, false, true);
                                                                BloodyExecutionMod.queueServerWork(52,() -> {
                                                                    if(entityiterator instanceof InstanceOf114514 instanceOf114514){
                                                                        AnimationPlayer.entity_use_command(entity,"/impactful @s shake 12 4 3");
                                                                        AnimationPlayer.entity_use_command(entityiterator,"/impactful @s shake 12 4 3");
                                                                        instanceOf114514.setShouldHideHead(true);
                                                                        entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                        for (int i = 0; i < 14; i++) {
                                                                            BloodyExecutionMod.queueServerWork(i * 4,() -> {
                                                                                entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                                entityiterator.playSound(BloodyBitsSounds.BLOOD_SPATTER.get(), 3, 1.0F / (entityiterator.random.nextFloat() * 0.2F + 0.9F));
                                                                            });
                                                                        }
                                                                    }
                                                                    if(entityiterator instanceof LivingEntity) {
                                                                        ((LivingEntity) entityiterator).addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 114514, 50, false, false));
                                                                    }
                                                                    entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                });
                                                            }
                                                        } else if (((Maincategory == CapabilityItem.WeaponCategories.UCHIGATANA) && entityiterator.isAlive())) {
                                                            //武士刀
                                                            AnimationPlayer.execute_event(entity, entityiterator, MyAnimations.HEADLESS_ATTACK_ONE_HAND_SWORD, MyAnimations.HEADLESS_UNDER_ATTACK_ONE_HAND_SWORD, 160, true, false, true);
                                                            BloodyExecutionMod.queueServerWork(52,() -> {
                                                                if(entityiterator instanceof InstanceOf114514 instanceOf114514){
                                                                    AnimationPlayer.entity_use_command(entity,"/impactful @s shake 12 4 3");
                                                                    AnimationPlayer.entity_use_command(entityiterator,"/impactful @s shake 12 4 3");
                                                                    instanceOf114514.setShouldHideHead(true);
                                                                    entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                    for (int i = 0; i < 14; i++) {
                                                                        BloodyExecutionMod.queueServerWork(i * 4,() -> {
                                                                            entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                            entityiterator.playSound(BloodyBitsSounds.BLOOD_SPATTER.get(), 3, 1.0F / (entityiterator.random.nextFloat() * 0.2F + 0.9F));
                                                                        });
                                                                    }
                                                                }
                                                                entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                            });
                                                        } else {
                                                            //一堆通用的
                                                            AnimationPlayer.execute_event(entity, entityiterator, MyAnimations.HEADLESS_ATTACK_ONE_HAND_SWORD, MyAnimations.HEADLESS_UNDER_ATTACK_ONE_HAND_SWORD, 160, true, false, true);
                                                            BloodyExecutionMod.queueServerWork(52,() -> {
                                                                if(entityiterator instanceof InstanceOf114514 instanceOf114514){
                                                                    AnimationPlayer.entity_use_command(entity,"/impactful @s shake 12 4 3");
                                                                    AnimationPlayer.entity_use_command(entityiterator,"/impactful @s shake 12 4 3");
                                                                    instanceOf114514.setShouldHideHead(true);
                                                                    entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                    for (int i = 0; i < 14; i++) {
                                                                        BloodyExecutionMod.queueServerWork(i * 4,() -> {
                                                                            entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                                            entityiterator.playSound(BloodyBitsSounds.BLOOD_SPATTER.get(), 3, 1.0F / (entityiterator.random.nextFloat() * 0.2F + 0.9F));
                                                                        });
                                                                    }
                                                                }
                                                                entityiterator.hurt(entity.level.damageSources.mobAttack(entity),2f);
                                                            });
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    });
                                }
                            }
                        });
                    }
                }
            }
		});
	}
}