package com.github.cu6;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@OnlyIn(Dist.CLIENT)
public class CursorHUDScreen extends Screen {

    public CursorHUDScreen() {
        super(Component.literal("Cursor HUD Screen"));
    }

    @Override
    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {

    }


    @Override
    public void renderTransparentBackground(GuiGraphics guiGraphics) {

    }
    @Override
    protected void init() {
        super.init();
        if (this.minecraft != null) {

            this.minecraft.mouseHandler.releaseMouse();
        }
    }
    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);

        Player player = this.minecraft.player;
        if (player == null) return;

        int screenWidth = (HUDTracker.guiWidth > 0) ? HUDTracker.guiWidth : this.width;
        int screenHeight = (HUDTracker.guiHeight > 0) ? HUDTracker.guiHeight : this.height;

        int centerX = screenWidth / 2;
        int bottom = screenHeight;

        int healthBaseY = bottom - 39;

        int healthRows = Mth.ceil((player.getMaxHealth() + player.getAbsorptionAmount()) / 20.0F);
        int healthHeight = healthRows * 10;

        if (isHovering(mouseX, mouseY, centerX - 91, healthBaseY - (healthHeight - 10), 81, healthHeight)) {
            renderHealthTooltip(guiGraphics, mouseX, mouseY, player);
        }

        if (player.getArmorValue() > 0) {

            int armorY = healthBaseY - healthHeight;
            if (isHovering(mouseX, mouseY, centerX - 91, armorY, 81, 9)) {
                renderArmorTooltip(guiGraphics, mouseX, mouseY, player);
            }
        }

        int foodY = bottom - 39;
        if (isHovering(mouseX, mouseY, centerX + 10, foodY, 81, 9)) {
            renderFoodTooltip(guiGraphics, mouseX, mouseY, player);
        }

        if (player.getAirSupply() < player.getMaxAirSupply()) {
            int airY = foodY - 10;
            if (isHovering(mouseX, mouseY, centerX + 10, airY, 81, 9)) {
                renderAirTooltip(guiGraphics, mouseX, mouseY, player);
            }
        }
        guiGraphics.drawString(this.font, "X: " + mouseX + " Y: " + mouseY, 10, 10, 0xFFFFFFFF);
    }
    private boolean isHovering(int mouseX, int mouseY, int boxX, int boxY, int width, int height) {
        return mouseX >= boxX && mouseX <= boxX + width && mouseY >= boxY && mouseY <= boxY + height;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {

        if (CCKeyMappings.UNLOCK_KEY.isActiveAndMatches(InputConstants.Type.MOUSE.getOrCreate(button))) {
            this.onClose();
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private void renderHealthTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY, Player player) {
        List<Component> tooltip = new ArrayList<>();
        float health = player.getHealth();
        float maxHealth = player.getMaxHealth();
        float absorption = player.getAbsorptionAmount();

        tooltip.add(Component.literal(" "));
        tooltip.add(Component.literal("§c❤ §f§l生命值: §c" + String.format("%.1f", health) + " §7/ §f" + String.format("%.1f", maxHealth)));
        tooltip.add(Component.literal(" "));

        if (absorption > 0) {
            tooltip.add(Component.literal("§e🛡 伤害吸收: §f+" + String.format("%.1f", absorption)));
            tooltip.add(Component.literal(" "));
        }

        guiGraphics.renderTooltip(this.font, tooltip, Optional.empty(), mouseX, mouseY);

    }

    private void renderArmorTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY, Player player) {
        List<Component> tooltip = new ArrayList<>();
        int armor = player.getArmorValue();
        double toughness = player.getAttributeValue(Attributes.ARMOR_TOUGHNESS);
        tooltip.add(Component.literal(" "));
        tooltip.add(Component.literal("§b\uD83D\uDEE1 §f护甲值: §b" + armor));
        tooltip.add(Component.literal(" "));
        if (toughness > 0) {
            tooltip.add(Component.literal("   §3护甲韧性: §f" + String.format("%.1f", toughness)));
            tooltip.add(Component.literal(" "));
        }

        guiGraphics.renderTooltip(this.font, tooltip, Optional.empty(), mouseX, mouseY);

    }

    private void renderFoodTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY, Player player) {
        List<Component> tooltip = new ArrayList<>();
        int food = player.getFoodData().getFoodLevel();
        float saturation = player.getFoodData().getSaturationLevel();
        tooltip.add(Component.literal(" "));
        tooltip.add(Component.literal("§6🍖 §f饱食度: §6" + food + " §7/ §f20"));
        tooltip.add(Component.literal(" "));
        tooltip.add(Component.literal("   §e饱和度: §f" + String.format("%.1f", saturation)));
        tooltip.add(Component.literal(" "));

        if (food >= 20) {
            tooltip.add(Component.literal("   §a✔ 回血中......"));
            tooltip.add(Component.literal(" "));
        } else if (food <= 6) {
            tooltip.add(Component.literal("   §c⚠ 无法奔跑"));
            tooltip.add(Component.literal(" "));
        }

        guiGraphics.renderTooltip(this.font, tooltip, Optional.empty(), mouseX, mouseY);

    }

    private void renderAirTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY, Player player) {
        List<Component> tooltip = new ArrayList<>();
        int air = player.getAirSupply();
        int maxAir = player.getMaxAirSupply();
        double airPercentage = (double) air / maxAir;

        tooltip.add(Component.literal(" "));
        tooltip.add(Component.literal("§b💧 §f氧气值：§b" + air + " §7/ §f" + maxAir));

        tooltip.add(Component.literal(" "));

        if (air <= 60) {
            tooltip.add(Component.literal("   §c⚠ 即将溺水！"));
            tooltip.add(Component.literal(" "));
        }

        guiGraphics.renderTooltip(this.font, tooltip, Optional.empty(), mouseX, mouseY);
    }

}