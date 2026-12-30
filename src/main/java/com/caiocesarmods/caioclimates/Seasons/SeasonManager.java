package com.caiocesarmods.caioclimates.Seasons;

import net.minecraft.world.server.ServerWorld;

public class SeasonManager {
    private SeasonManager() {}

    public static void tick(ServerWorld world) {

        world.getCapability(SeasonCapability.SEASON_DATA).ifPresent(data -> {

            SeasonalPhase current = SeasonalPhase.getPhase(world.getDayTime());

            data.updateSeason(current);
        });
    }
}
