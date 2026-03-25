package com.github.cu6;

import com.github.cu6.api.HudArea;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber(value = net.neoforged.api.distmarker.Dist.CLIENT)
public class HudAreaCollector {

    @SubscribeEvent
    public static void onRender(RenderGuiEvent.Pre event) {
        HudAreaRegistry.clear();
    }

    @SubscribeEvent
    public static void onRenderPost(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        Gui gui = mc.gui;

        int width = event.getGuiGraphics().guiWidth();
        int height = event.getGuiGraphics().guiHeight();

        int healthX = width / 2 - 91;
        int healthY = height - gui.leftHeight;

        HudAreaRegistry.register(new HudArea(
                "health",
                healthX,
                healthY - 10,
                80,
                10
        ));

        int foodX = width / 2 + 91 - 80;
        int foodY = height - gui.rightHeight;

        HudAreaRegistry.register(new HudArea(
                "food",
                foodX,
                foodY - 10,
                80,
                10
        ));
    }
}