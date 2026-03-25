package com.github.cu6;

import com.github.cu6.api.HudArea;
import com.github.cu6.api.iface.IHudTooltipProvider;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.client.event.RenderGuiEvent;

public class HudTooltipRenderer {

    public static void render(RenderGuiEvent.Post event) {

        if (!CursorController.isFree()) return;

        Minecraft mc = Minecraft.getInstance();

        double mouseX = mc.mouseHandler.xpos() * event.getGuiGraphics().guiWidth() / mc.getWindow().getScreenWidth();
        double mouseY = mc.mouseHandler.ypos() * event.getGuiGraphics().guiHeight() / mc.getWindow().getScreenHeight();

        GuiGraphics g = event.getGuiGraphics();
        Font font = mc.font;

        for (HudArea area : HudAreaRegistry.getAreas()) {

            if (!area.isMouseOver(mouseX, mouseY)) continue;

            for (IHudTooltipProvider provider : HudTooltipRegistry.getProviders()) {

                if (!provider.getTargetAreaId().equals(area.id())) continue;

                var tooltip = provider.getTooltip(mc);

                if (!tooltip.isEmpty()) {
                    g.renderTooltip(font, (Component) tooltip, (int) mouseX, (int) mouseY);
                    return;
                }
            }
        }
    }
}