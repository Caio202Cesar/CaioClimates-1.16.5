package com.caiocesarmods.caioclimates.Seasons.api;

import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.util.RegistryKey;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;

import java.util.HashMap;
import java.util.Map;

public class SeasonManager {

    private static final Map<RegistryKey<World>, SeasonalPhase> LAST_PHASE = new HashMap<>();

    private SeasonManager() {}

    public static void tick(ServerWorld world) {

        SeasonalPhase current =
                SeasonalPhase.getPhase(world.getDayTime());

        SeasonalPhase previous =
                LAST_PHASE.get(world.getDimensionKey());

        if (previous == null) {
            LAST_PHASE.put(world.getDimensionKey(), current);
            return;
        }

        if (current != previous) {

            world.getCapability(SeasonCapability.SEASON_DATA).ifPresent(ISeasonData::incrementRevision);

            LAST_PHASE.put(world.getDimensionKey(), current);

            SeasonChangeManager.onSeasonChanged(world);
        }
    }
}