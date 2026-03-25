package com.github.cu6;

import net.minecraft.client.Minecraft;

public class CursorController {
    private static boolean freeCursor = false;

    public static boolean isFree() {
        return freeCursor;
    }

    public static void toggle() {
        Minecraft mc = Minecraft.getInstance();
        freeCursor = !freeCursor;

        if (freeCursor) {
            mc.mouseHandler.releaseMouse();
        } else {
            mc.mouseHandler.grabMouse();
        }
    }
}
