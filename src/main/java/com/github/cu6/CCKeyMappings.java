package com.github.cu6;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import org.lwjgl.glfw.GLFW;

public class CCKeyMappings {

    public static final String KEY_CATEGORY = "key.categories.cu6_cursor";
    public static final String KEY_UNLOCK = "key.cu6_cursor.unlock";

    public static final KeyMapping UNLOCK_KEY = new KeyMapping(
            KEY_UNLOCK,
            KeyConflictContext.UNIVERSAL,
            InputConstants.Type.MOUSE,
            GLFW.GLFW_MOUSE_BUTTON_MIDDLE,
            KEY_CATEGORY
    );

}
