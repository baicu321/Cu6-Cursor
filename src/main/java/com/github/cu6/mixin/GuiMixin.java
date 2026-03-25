package com.github.cu6.mixin;

import com.github.cu6.HUDTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiMixin {
    @Shadow
    public int leftHeight;
    @Shadow
    public int rightHeight;

    @Inject(method = "renderPlayerHealth", at = @At("TAIL"))
    private void captureHUDDimensions(GuiGraphics guiGraphics, CallbackInfo ci) {
        // 将原版的私有字段同步到我们的 Tracker 中
        HUDTracker.lastLeftHeight = this.leftHeight;
        HUDTracker.lastRightHeight = this.rightHeight;
        HUDTracker.guiWidth = guiGraphics.guiWidth();
        HUDTracker.guiHeight = guiGraphics.guiHeight();
    }
}