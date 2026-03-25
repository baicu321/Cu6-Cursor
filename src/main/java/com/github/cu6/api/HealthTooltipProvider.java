package com.github.cu6.api;

import com.github.cu6.api.iface.IHudTooltipProvider;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.util.List;

public class HealthTooltipProvider implements IHudTooltipProvider {

    @Override
    public String getTargetAreaId() {
        return "health";
    }

    @Override
    public List<Component> getTooltip(Minecraft mc) {
        var p = mc.player;

        return List.of(
                Component.literal("Health: " + p.getHealth() + "/" + p.getMaxHealth())
        );
    }
}