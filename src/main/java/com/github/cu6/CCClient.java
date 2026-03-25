package com.github.cu6;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;

@EventBusSubscriber(value = Dist.CLIENT, modid = Cu6Cursor.MOD_ID)
public class CCClient {

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        while (CCKeyMappings.FREE_CURSOR.consumeClick()) {
            System.out.println("KEY PRESSED");
            CursorController.toggle();
        }
    }

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        HudTooltipRenderer.render(event);
    }
}
