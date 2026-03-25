package com.github.cu6.api.iface;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.util.List;

public interface IHudTooltipProvider {

    String getTargetAreaId();

    List<Component> getTooltip(Minecraft mc);
}