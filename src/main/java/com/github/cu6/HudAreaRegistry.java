package com.github.cu6;

import com.github.cu6.api.HudArea;

import java.util.*;

public class HudAreaRegistry {

    private static final Map<String, HudArea> AREAS = new HashMap<>();

    public static void register(HudArea area) {
        AREAS.put(area.id(), area);
    }

    public static Collection<HudArea> getAreas() {
        return AREAS.values();
    }

    public static HudArea get(String id) {
        return AREAS.get(id);
    }

    public static void clear() {
        AREAS.clear();
    }
}