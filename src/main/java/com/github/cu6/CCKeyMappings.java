package com.github.cu6;

import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(value = Dist.CLIENT, modid = Cu6Cursor.MOD_ID)
public class CCKeyMappings {

    public static final KeyMapping FREE_CURSOR = new KeyMapping(
            "key.cu6_cursor.free_cursor",
            GLFW.GLFW_MOUSE_BUTTON_MIDDLE,
            "key.categories.misc"
    );

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(FREE_CURSOR);
    }
}
