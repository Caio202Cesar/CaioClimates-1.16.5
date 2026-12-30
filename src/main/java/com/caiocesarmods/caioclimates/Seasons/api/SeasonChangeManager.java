package com.caiocesarmods.caioclimates.Seasons.api;

import net.minecraft.world.server.ServerWorld;

public class SeasonChangeManager {

    public static void onSeasonChanged(ServerWorld world) {
        System.out.println("Season changed!");

        //if (data.updateSeason(current)) {SeasonChangeManager.onSeasonChanged(world);}
    }
}
