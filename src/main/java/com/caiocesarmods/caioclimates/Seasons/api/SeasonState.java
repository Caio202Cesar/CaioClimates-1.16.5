package com.caiocesarmods.caioclimates.Seasons.api;

import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.world.server.ServerWorld;

public class SeasonState {
    private static SeasonalPhase lastPhase = null;

    public static boolean hasChanged(ServerWorld world) {

        SeasonalPhase current = SeasonalPhase.getPhase(world.getDayTime());

        if (lastPhase == null) {
            lastPhase = current;
            return false;
        }

        if (current != lastPhase) {
            lastPhase = current;
            return true;
        }

        return false;
    }

    public static SeasonalPhase getCurrent(ServerWorld world) {
        return SeasonalPhase.getPhase(world.getDayTime());
    }
}
