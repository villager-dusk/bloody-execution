package net.bili114514.init;

import net.bili114514.BloodyExecutionMod;
import net.bili114514.entity.EntityForHeadLessEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class MyEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, BloodyExecutionMod.MODID);

	public static final RegistryObject<EntityType<EntityForHeadLessEntity>> ENTITY_FOR_HEAD_LESS_ENTITY = register("entity_for_head_less_entity",
			EntityType.Builder.<EntityForHeadLessEntity>of(EntityForHeadLessEntity::new, MobCategory.MISC).setCustomClientFactory(EntityForHeadLessEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));


	private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(MyEntities.ENTITY_FOR_HEAD_LESS_ENTITY.get(), EntityForHeadLessEntity.createAttributes().build());
		//event.put(BuxinModEntities.HEROBRINE_SPAWN_ENTITY.get(),HerobrineSpawnEntity.createAttributes().build());
	}
}
