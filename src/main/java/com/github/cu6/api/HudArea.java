package com.github.cu6.api;

public record HudArea(
        String id,
        int x, int y,
        int width, int height
) {
    public boolean isMouseOver(double mx, double my) {
        return mx >= x && mx <= x + width &&
                my >= y && my <= y + height;
    }
}
