package com.github.cu6;

public class HUDTracker {
    // 记录左侧和右侧的实时占用高度
    public static int lastLeftHeight = 39;
    public static int lastRightHeight = 39;

    // 记录屏幕宽高，方便计算 X 轴
    public static int guiWidth;
    public static int guiHeight;
}