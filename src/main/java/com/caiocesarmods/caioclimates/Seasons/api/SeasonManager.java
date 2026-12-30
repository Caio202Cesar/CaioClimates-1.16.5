package com.caiocesarmods.caioclimates.Seasons.api;

import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.util.RegistryKey;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;

import java.util.HashMap;
import java.util.Map;

public class SeasonManager {

    public static final Map<RegistryKey<World>, SeasonalPhase> LAST_PHASE = new HashMap<>();

    private SeasonManager() {}

    public static void notifySeasonChanged(ServerWorld world) {

        world.getCapability(SeasonCapability.SEASON_DATA).ifPresent(data -> {
            data.incrementRevision();

            System.out.println(
                    "Season revision = " + data.getRevision()
            );
        });

        SeasonChangeManager.onSeasonChanged(world);
    }
}