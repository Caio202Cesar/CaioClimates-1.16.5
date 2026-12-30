package com.caiocesarmods.caioclimates.Seasons.api;

import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.world.server.ServerWorld;

public class SeasonManager {
    private SeasonManager() {}

    public static void tick(ServerWorld world) {

        world.getCapability(SeasonCapability.SEASON_DATA).ifPresent(data -> {

            SeasonalPhase current =
                    SeasonalPhase.getPhase(world.getDayTime());

            if (data.updateSeason(current)) {

                SeasonChangeManager.onSeasonChanged(world);

                System.out.println(
                        "Season changed to " +
                                current +
                                " (revision " +
                                data.getRevision() +
                                ")");
            }
        });
    }
}
