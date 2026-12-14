package com.caiocesarmods.caioclimates.Seasons;

import net.minecraft.world.server.ServerWorld;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

//Blacklist (do not apply): mulberry, pink peppers, olive
//Harvest Season Blacklist (don't drop the fruit in harvest season): persimmon, rowan, pomegranate, hawthorn
public enum FruitSeason {
    //Caio Cesar's Naturalistic Voyage
    APPLE(Season.SUMMER, Season.FALL),
    PEACH(Season.SUMMER, Season.FALL);
    //Brazilian Biomes

    private final Season fruitGrowSeason; //This season is where the fruit appears on the tree.
    private final Season harvestSeason;
    FruitSeason(Season fruitGrowSeason, Season harvestSeason) {

        this.fruitGrowSeason = fruitGrowSeason;
        this.harvestSeason = harvestSeason;

    }

    ///Fruit ripening season = here, all the fruit reaches maturity.
    public boolean isFruitRipeSeason(ServerWorld world) {

        Season currentSeason = Season.valueOf(Season.getSeason(world.getDayTime()));

        return harvestSeason.equals(currentSeason);
    }


    ///Season where the fruit drop from the tree (or the fruiting block random ticks to another, like to autumn or winter ones)
    public boolean isHarvestSeason(ServerWorld world) {

        Season currentSeason = Season.valueOf(Season.getSeason(world.getDayTime()));

        return currentSeason == harvestSeason;
    }

    public boolean canGrow(ServerWorld world) {

        Season currentSeason = Season.valueOf(Season.getSeason(world.getDayTime()));

        return currentSeason == fruitGrowSeason
                && !isHarvestSeason(world);

    }

    public float getGrowthChance(ServerWorld world) {
        if (!canGrow(world)) {
            return 0.0F;
        }

        return 1.0F;
    }
}
