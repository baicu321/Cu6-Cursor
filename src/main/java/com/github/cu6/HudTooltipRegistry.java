package com.github.cu6;

import com.github.cu6.api.iface.IHudTooltipProvider;

import java.util.ArrayList;
import java.util.List;

public class HudTooltipRegistry {

    private static final List<IHudTooltipProvider> PROVIDERS = new ArrayList<>();

    public static void register(IHudTooltipProvider provider) {
        PROVIDERS.add(provider);
    }

    public static List<IHudTooltipProvider> getProviders() {
        return PROVIDERS;
    }
}