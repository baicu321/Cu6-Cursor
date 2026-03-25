package com.github.cu6;

import com.github.cu6.api.HealthTooltipProvider;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@Mod(Cu6Cursor.MOD_ID)
public class Cu6Cursor {
    public static final String MOD_ID = "cu6_cursor";

    public Cu6Cursor(IEventBus modEventBus, ModContainer modContainer) {

    }

    @SubscribeEvent
    public static void init(FMLClientSetupEvent event) {
        HudTooltipRegistry.register(new HealthTooltipProvider());
    }
}
