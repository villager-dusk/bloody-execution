package net.bili114514.handler;

import net.bili114514.interfaces.InstanceOf114514;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class ForgeEvent {
    @SubscribeEvent
    public static void onKnockback(LivingKnockBackEvent event) {
        if(event.isCancelable()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onReSpawn(PlayerEvent.PlayerRespawnEvent event){
        if(event.getEntity() instanceof InstanceOf114514 instanceOf114514){
            instanceOf114514.setShouldHideHead(false);
        }
    }

    @SubscribeEvent
    public static void onLoggedIn(PlayerEvent.PlayerLoggedInEvent event){
        if(event.getEntity() instanceof InstanceOf114514 instanceOf114514){
            instanceOf114514.setShouldHideHead(false);
        }
    }

    @SubscribeEvent
    public static void onLoggedOut(PlayerEvent.PlayerLoggedOutEvent event){
        if(event.getEntity() instanceof InstanceOf114514 instanceOf114514){
            instanceOf114514.setShouldHideHead(false);
        }
    }
}
