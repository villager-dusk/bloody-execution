

package net.bili114514.init;


import net.bili114514.BloodyExecutionMod;
import net.bili114514.network.PutEntityToDieMessage;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
public class MyKeyMappings {

	public static final KeyMapping PUT_ENTITY_TO_DIE = new KeyMapping("key.bloody_execution.put_entity_to_die", GLFW.GLFW_KEY_LEFT_ALT, "key.categories.bloody_execution") {
		private boolean isDownOld = false;
		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				BloodyExecutionMod.PACKET_HANDLER.sendToServer(new PutEntityToDieMessage(0, 0));
				if (Minecraft.getInstance().player != null) {
					PutEntityToDieMessage.pressAction(Minecraft.getInstance().player, 0, 0);
				}
			}
			isDownOld = isDown;
		}
	};

	@SubscribeEvent
	public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
		event.register(PUT_ENTITY_TO_DIE);
	}

	@Mod.EventBusSubscriber({Dist.CLIENT})
	public static class KeyEventListener {
		@SubscribeEvent
		public static void onClientTick(TickEvent.ClientTickEvent event) {
			if (Minecraft.getInstance().screen == null) {
				PUT_ENTITY_TO_DIE.consumeClick();
			}
		}
	}
}
