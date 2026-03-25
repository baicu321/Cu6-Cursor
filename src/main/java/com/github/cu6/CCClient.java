package com.github.cu6;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;


@EventBusSubscriber(value = Dist.CLIENT, modid = Cu6Cursor.MOD_ID)
public class CCClient {
    @SubscribeEvent
    public static void onKeyRegister(RegisterKeyMappingsEvent event) {
        event.register(CCKeyMappings.UNLOCK_KEY);
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        if (CCKeyMappings.UNLOCK_KEY.consumeClick()) {
            if (mc.screen instanceof CursorHUDScreen) {
                mc.setScreen(null);
            } else {
                mc.setScreen(new CursorHUDScreen());
            }
        }

    }

}
