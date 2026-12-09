package net.bili114514.my_method;

import net.bili114514.BloodyExecutionMod;
import net.bili114514.gameaseet.parents.HeadLessAnimations;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.SkeletonModel;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.animation.types.*;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.model.armature.*;
import yesman.epicfight.particle.EpicFightParticles;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.effect.EpicFightMobEffects;

public class AnimationPlayer {
    public static void playAnimation(Entity entity, StaticAnimation animation){
        if (!entity.level.isClientSide()) {
            try {
                entity.getCapability(EpicFightCapabilities.CAPABILITY_ENTITY).ifPresent(EntityPatch -> {
                    if (EntityPatch instanceof LivingEntityPatch<?> LivingEntityPatch) {
                        LivingEntityPatch.playAnimationSynchronized(animation, 0F);
                    }
                });
            } catch (Exception e){
                System.err.println("entity " + entity.getDisplayName().getString() +" was failed to play animation: " + animation.getLocation() + " err in : " + e);
            }
        }
    }

    public static void execute_event(Entity attackentity, Entity underattackentity, StaticAnimation attackanimation, StaticAnimation underattackanimation, int kill_wait_time, boolean enablesound, boolean enablelog, boolean kill){
        try {
            if(attackentity instanceof LivingEntity && underattackentity instanceof LivingEntity && attackentity != underattackentity && !attackentity.level.isClientSide) {
                if(attackentity instanceof Mob mob){
                    mob.setSpeed(0);
                    mob.getNavigation().stop();
                }
                LevelAccessor world = attackentity.level();
                double dx = underattackentity.getX(), dy = underattackentity.getY(), dz = underattackentity.getZ();
                if (enablelog) {
                    System.out.println(attackentity.getDisplayName().getString() +  " has executed successfully");
                }
                attackentity.getCapability(EpicFightCapabilities.CAPABILITY_ENTITY).ifPresent(EntityPatch -> {
                    if (EntityPatch instanceof LivingEntityPatch<?> LivingEntityPatch) {
                        LivingEntityPatch.playAnimationSynchronized(attackanimation, 0);
                    }
                });
                if(underattackentity instanceof Mob mob){
                    mob.getNavigation().stop();
                    mob.setSpeed(0);
                }
                underattackentity.getCapability(EpicFightCapabilities.CAPABILITY_ENTITY).ifPresent(EntityPatch -> {
                    if (EntityPatch instanceof LivingEntityPatch<?> LivingEntityPatch) {
                        LivingEntityPatch.playAnimationSynchronized(underattackanimation, 0);
                    }
                });
                /*
                if (underattackentity instanceof Player) {
                    underattackentity.sendSystemMessage(Component.literal("§e" + "你被" + attackentity.getDisplayName().getString() + "残忍的处决了!"));
                }

                 */
                attackentity.lookAt(EntityAnchorArgument.Anchor.EYES, new Vec3((underattackentity.getX()), (underattackentity.getY()), (underattackentity.getZ())));
                underattackentity.lookAt(EntityAnchorArgument.Anchor.EYES, new Vec3(attackentity.getX(), attackentity.getY() + 1.0, attackentity.getZ()));
                Vec3 viewVec = ((LivingEntity) underattackentity).getViewVector(1.0F);
                attackentity.teleportTo(((LivingEntity) underattackentity).getX() + viewVec.x() * 1.5, ((LivingEntity) underattackentity).getY(), ((LivingEntity) underattackentity).getZ() + viewVec.z() * 1.51);
                ((LivingEntity) underattackentity).addEffect(new MobEffectInstance((MobEffect) EpicFightMobEffects.STUN_IMMUNITY.get(), 999, 2, false, false));
                ((LivingEntity) attackentity).addEffect(new MobEffectInstance((MobEffect) EpicFightMobEffects.STUN_IMMUNITY.get(), 999, 2, false, false));
                ((LivingEntity) attackentity).addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 70, 50, false, false));
                ((LivingEntity) underattackentity).addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 999, 50, false, false));
                ((LivingEntity) attackentity).addEffect(new MobEffectInstance((MobEffect) MobEffects.MOVEMENT_SLOWDOWN, 130, 0, false, false));
                AnimationPlayer.play_sound(attackentity.level(), underattackentity.getX(), underattackentity.getY(), underattackentity.getZ(), "buxin:dark_souls_3_execute");
                BloodyExecutionMod.queueServerWork(kill_wait_time, () -> {
                    //Method_114514.entity_use_command(attackentity, "/impactful @s shake 30 3 3");
                    if (world instanceof ServerLevel _level && !(attackanimation instanceof HeadLessAnimations)) {
                        _level.sendParticles((SimpleParticleType) (EpicFightParticles.BLADE_RUSH_SKILL.get()), dx, (dy + 1.3), dz, 1, 0.25, 0.3, 0.25, 0.2);
                    }
                    if(attackentity instanceof LivingEntity) {
                        if (kill) {
                            if(!(attackanimation instanceof HeadLessAnimations)) {
                                underattackentity.hurt(attackentity.level.damageSources.mobAttack((LivingEntity) attackentity), 114514);
                            } else {
                                underattackentity.hurt(attackentity.level.damageSources.mobAttack((LivingEntity) attackentity),10000);
                                //underattackentity.kill();
                                if(underattackentity instanceof LivingEntity livingEntity) {
                                    livingEntity.setHealth(0);
                                    livingEntity.deathTime = 19;  // 跳过死亡动画
                                    livingEntity.invulnerableTime = 0;
                                    livingEntity.remove(Entity.RemovalReason.KILLED);
                                }
                            }
                        } else {
                            underattackentity.hurt(attackentity.level.damageSources.mobAttack((LivingEntity) attackentity), (float) (((LivingEntity) underattackentity).getMaxHealth() * 0.15));
                        }
                    }
                    if (!attackentity.level.isClientSide() && attackentity.getServer() != null) {
                        if (enablesound && !(attackanimation instanceof HeadLessAnimations)) {
                            AnimationPlayer.play_sound(attackentity.level(), underattackentity.getX(), underattackentity.getY(), underattackentity.getZ(), "epicfight:entity.hit.eviscerate");
                        }
                        if (attackentity instanceof Player && !(attackanimation instanceof HeadLessAnimations)) {
                            if (underattackentity instanceof ServerPlayer) {
                                AnimationPlayer.entity_use_command(attackentity, "/impactful @s shake 30 4 3");
                            }
                        }
                    }
                });
            }
        } catch (Exception e) {
        }
    }

    public static boolean isHumanoid(LivingEntity entity) {
        if(entity.level().isClientSide){
            EntityRenderDispatcher dispatcher = Minecraft.getInstance().getEntityRenderDispatcher();
            EntityRenderer<?> renderer = dispatcher.getRenderer(entity);
            if (renderer instanceof LivingEntityRenderer) {
                EntityModel<?> model = ((LivingEntityRenderer<?, ?>) renderer).getModel();
                return model instanceof HumanoidModel || model instanceof PlayerModel || model instanceof SkeletonModel<?> || model.getClass().getSimpleName().contains("Humanoid");
            }
            return false;
        } else {
            return !(entity instanceof Animal);
        }
    }

    public static Joint getHeadJoint(LivingEntityPatch<?> patch) {
        if (patch == null) return null;

        Armature armature = patch.getArmature();
        if (armature == null) return null;

        if (armature instanceof HumanoidArmature a) return a.head;
        if (armature instanceof CreeperArmature a) return a.head;
        if (armature instanceof EndermanArmature a) return a.head;
        if (armature instanceof SpiderArmature a) return a.head;
        if (armature instanceof IronGolemArmature a) return a.head;
        if (armature instanceof RavagerArmature a) return a.head;
        if (armature instanceof HoglinArmature a) return a.head;
        if (armature instanceof DragonArmature a) return a.head;
        if (armature instanceof WitherArmature a) return a.headM;
        if (armature instanceof VexArmature a) return a.head;
        if (armature instanceof PiglinArmature a) return a.head;

        return null;
    }

    private static DynamicAnimation animation;
    public static DynamicAnimation entity_getAnimation(Entity entity){
        entity.getCapability(EpicFightCapabilities.CAPABILITY_ENTITY).ifPresent(entitypatch -> {
            if (entitypatch instanceof LivingEntityPatch<?> livingEntityPatch) {
                animation = livingEntityPatch.getAnimator().getPlayerFor((DynamicAnimation) null).getAnimation();
            }
        });
        return animation;
    }
    public static DynamicAnimation getAnimation(Entity entity){
        entity.getCapability(EpicFightCapabilities.CAPABILITY_ENTITY).ifPresent(entitypatch -> {
            if (entitypatch instanceof LivingEntityPatch<?> livingEntityPatch) {
                animation = livingEntityPatch.getAnimator().getPlayerFor((DynamicAnimation) null).getAnimation();
            }
        });
        return animation;
    }

    public static DynamicAnimation getAnimation(LivingEntityPatch<?> livingEntityPatch){
        return livingEntityPatch.getAnimator().getPlayerFor(null).getAnimation();
    }

    public static int getAnimationId(StaticAnimation animation){
        return animation.getId();
    }
    public static float getAnimationConvertTime(StaticAnimation animation){ return animation.getConvertTime(); }
    public static float getAnimationTotalTime(StaticAnimation animation){return animation.getTotalTime();}
    public static ResourceLocation getAnimationLocation(StaticAnimation animation){return animation.getLocation();}
    public static ResourceLocation getAnimationRegistryName(StaticAnimation animation){return animation.getRegistryName();}

    public static LivingEntityPatch<?> getlivingEntityPatch(Entity entity){
        return (LivingEntityPatch<?>) EpicFightCapabilities.getEntityPatch(entity, LivingEntityPatch.class) != null ? (LivingEntityPatch<?>) EpicFightCapabilities.getEntityPatch(entity, LivingEntityPatch.class) : null;
    }
    public static PlayerPatch<?> getplayerPatch(Player player){
        return (PlayerPatch<?>) EpicFightCapabilities.getEntityPatch(player, PlayerPatch.class) != null ? (PlayerPatch<?>) EpicFightCapabilities.getEntityPatch(player, PlayerPatch.class) : null;
    }
    public static Vec3 getJointPosition(Entity entity, Vec3f translation, Joint joint, float handToTip, double yOffset) {
        LivingEntityPatch<?> entitypatch = EpicFightCapabilities.getEntityPatch(entity, LivingEntityPatch.class);
        if (entitypatch == null || joint == null) return null;

        float interpolation = 0.0F;
        OpenMatrix4f m = entitypatch.getArmature().getBindedTransformFor(entitypatch.getAnimator().getPose(interpolation), joint);

        if(m != null) {
            if (translation != null) {
                OpenMatrix4f tLocal = new OpenMatrix4f().translate(translation);
                OpenMatrix4f.mul(m, tLocal, m);
            }

            if (handToTip != 0.0f) {
                OpenMatrix4f tipOffset = new OpenMatrix4f().translate(new Vec3f(0.0F, 0.0F, -handToTip));
                OpenMatrix4f.mul(m, tipOffset, m);
            }

            float yawRad = (float) -Math.toRadians(((LivingEntity) entitypatch.getOriginal()).yBodyRotO + 180.0F);
            OpenMatrix4f worldYaw = new OpenMatrix4f().rotate(yawRad, new Vec3f(0.0F, 1.0F, 0.0F));
            OpenMatrix4f.mul(worldYaw, m, m);

            LivingEntity base = (LivingEntity) entitypatch.getOriginal();
            return new Vec3(
                    m.m30 + base.getX(),
                    m.m31 + (base.getY() + (entity.getBbHeight() / 1.8) - 1.0) + yOffset,
                    m.m32 + base.getZ()
            );
        }
        return entity.getEyePosition();
    }

    public static void play_sound(Level level, Vec3 pos, String soundpath){
        double x = pos.x, y = pos.y, z = pos.z;
        try {
            if (!level.isClientSide()) {
                level.playSound(null, new BlockPos((int)x, (int)y, (int)z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundpath)), SoundSource.NEUTRAL, 1, 1);
            } else {
                level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundpath)), SoundSource.NEUTRAL, 1, 1, false);
            }
        } catch (Exception e){
            System.err.println("failed to playsonund : " + soundpath + " , err in : " + e);
        }
    }

    public static void play_sound(LevelAccessor level, double x, double y, double z, String soundPath){
        try {
            if (level instanceof Level _level) {
                if (!_level.isClientSide()) {
                    _level.playSound(null, new BlockPos((int)x, (int)y, (int)z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundPath)), SoundSource.NEUTRAL, 1, 1);
                } else {
                    _level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundPath)), SoundSource.NEUTRAL, 1, 1, false);
                }
            }
        } catch (Exception e){
            System.err.println("failed to playsonund : " + soundPath + " , err in : " + e);
        }
    }

    public static void play_sound(Entity entity, String soundPath){
        if(entity == null || entity.level().isClientSide){
            return;
        }
        Level _level = entity.level();
        double x = entity.getX(), y = entity.getY(), z = entity.getZ();
        try {
            if (!_level.isClientSide()) {
                _level.playSound(null, new BlockPos((int)x, (int)y, (int)z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundPath)), SoundSource.NEUTRAL, 1.5f, 1);
            } else {
                _level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundPath)), SoundSource.NEUTRAL, 1.5f, 1, false);
            }
        } catch (Exception e){
            System.err.println("failed to playsonund : " + soundPath + " , err in : " + e);
        }
    }

    public static void play_sound(Entity entity, String soundPath, float xd, float yd){
        if(entity == null){
            return;
        }
        Level _level = entity.level();
        double x = entity.getX(), y = entity.getY(), z = entity.getZ();
        try {
            if (!_level.isClientSide()) {
                _level.playSound(null, new BlockPos((int)x, (int)y, (int)z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundPath)), SoundSource.NEUTRAL, xd, yd);
            } else {
                _level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundPath)), SoundSource.NEUTRAL, xd, yd, false);
            }
        } catch (Exception e){
            System.err.println("failed to playsonund : " + soundPath + " , err in : " + e);
        }
    }

    public static void play_sound(Level world, Vec3 pos, String soundpath, float xd, float yd){
        if(world == null || pos == null){
            return;
        }
        double x = pos.x, y = pos.y, z = pos.z;
        try {
            if (!world.isClientSide()) {
                world.playSound(null, new BlockPos((int)x, (int)y, (int)z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundpath)), SoundSource.NEUTRAL, xd, yd);
            } else {
                world.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundpath)), SoundSource.NEUTRAL, xd, yd, false);
            }
        } catch (Exception e){
            System.err.println("failed to playsonund : " + soundpath + " , err in : " + e);
        }
    }

    public static void entity_use_command(Entity entity,String command){
        /*
        if(entity == null){
            return;
        }
        try {
            if (!entity.level.isClientSide() && entity.getServer() != null && entity.level.getServer() != null) {
                entity.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, entity.position(), entity.getRotationVector(), entity.level instanceof ServerLevel ? (ServerLevel) entity.level : null, 4, entity.getName().getString(), entity.getDisplayName(), entity.level.getServer(), entity), command);
            }
        } catch (Exception e){
            BuxinMod.LOGGER.error("{} was failed to use command : {} , err in : {}", entity.getDisplayName().getString(), command, e);
        }

         */
        if (entity == null || entity.level().isClientSide()) return;
        if (command == null || command.isEmpty()) return;
        MinecraftServer server = entity.level().getServer();
        if (server == null) return;

        try {
            server.getCommands().performPrefixedCommand(
                    new CommandSourceStack(
                            CommandSource.NULL,
                            entity.position(),
                            entity.getRotationVector(),
                            (ServerLevel) entity.level(),
                            4,
                            entity.getName().getString(),
                            entity.getDisplayName(),
                            server,
                            entity
                    ),
                    command
            );
        } catch (Exception ignored) {}

    }

    public static void entity_use_command(LivingEntityPatch<?> entityPatch,String command){
        LivingEntity entity = entityPatch.getOriginal();
        if(entity == null){
            return;
        }
        try {
            if (!entity.level.isClientSide() && entity.getServer() != null && entity.level.getServer() != null) {
                entity.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, entity.position(), entity.getRotationVector(), entity.level instanceof ServerLevel ? (ServerLevel) entity.level : null, 4, entity.getName().getString(), entity.getDisplayName(), entity.level.getServer(), entity), command);
            }
        } catch (Exception e){
            BloodyExecutionMod.LOGGER.error("{} was failed to use command : {} , err in : {}", entity.getDisplayName().getString(), command, e);
        }
    }

    public static void level_use_command(Level level,Vec3 pos,String command){
        if (level instanceof ServerLevel _level)
            _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, pos, Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(), command);
    }
}
