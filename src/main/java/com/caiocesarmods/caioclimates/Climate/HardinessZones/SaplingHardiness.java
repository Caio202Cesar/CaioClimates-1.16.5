package com.caiocesarmods.caioclimates.Climate.HardinessZones;

import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;

import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

public class SaplingHardiness {
    private final int minZone;
    private final int maxZone;
    private final int minSaplingWinterHardiness;
    private final int leafColdHardiness;

    private final float minDownfall;
    private final float maxDownfall;

    private final SummerHeat minSummerHeat;
    private final SummerHeat maxSummerHeat;
    private final SummerHeat maxSaplingSummerHardiness;
    private final SummerHeat leafScorchingTemperature;

    private final Biome.RainType restrictedRainType;
    //private final Biome.RainType restrictedRainTypeForSapling;

    private final Set<DroughtPattern> restrictedDroughtPatterns;

    private final boolean canGrowUnderGlass;
    private final boolean needsCanopySheltering;

    public SaplingHardiness(int minZone,
                            int maxZone,
                            int minSaplingWinterHardiness,
                            int leafColdHardiness,
                            float minDownfall,
                            float maxDownfall,
                            SummerHeat minSummerHeat,
                            SummerHeat maxSummerHeat,
                            SummerHeat maxSaplingSummerHardiness,
                            SummerHeat leafScorchingTemperature,
                            Biome.RainType restrictedRainType,
                            boolean canGrowUnderGlass,
                            boolean needsCanopySheltering,
                            DroughtPattern[] restrictedDroughtPatterns) {

        this.minZone = minZone;
        this.maxZone = maxZone;
        this.minSaplingWinterHardiness = minSaplingWinterHardiness;
        this.leafColdHardiness = leafColdHardiness;
        this.minDownfall = minDownfall;
        this.maxDownfall = maxDownfall;
        this.minSummerHeat = minSummerHeat;
        this.maxSummerHeat = maxSummerHeat;
        this.maxSaplingSummerHardiness = maxSaplingSummerHardiness;
        this.leafScorchingTemperature = leafScorchingTemperature;
        this.restrictedRainType = restrictedRainType;
        this.canGrowUnderGlass = canGrowUnderGlass;
        this.needsCanopySheltering = needsCanopySheltering; //trees like yerba-mate, tea, imbuia
        this.restrictedDroughtPatterns = EnumSet.noneOf(DroughtPattern.class);

        if (restrictedDroughtPatterns != null) {
            Collections.addAll(this.restrictedDroughtPatterns, restrictedDroughtPatterns);
        }
    }

    public Set<DroughtPattern> getRestrictedDroughtPatterns() {
        return restrictedDroughtPatterns;
    }

    public boolean isSuitable(int zone) {
        return zone >= minZone && zone <= maxZone;
    }

    public int getMinZone() {return minZone;}

    public int getMaxZone() {return maxZone;}

    //Gives the sheltering need for sapling during winter
    public int getMinSaplingWinterHardiness() {
        return minSaplingWinterHardiness;
    }

    public boolean isDownfallSuitable(float downfall) {
        return downfall >= minDownfall && downfall <= maxDownfall;
    }

    public float getMinDownfall() {
        return minDownfall;
    }

    public float getMaxDownfall() {
        return maxDownfall;
    }

    //Gives the sheltering need for sapling during summer
    public SummerHeat getMaxSaplingSummerHardiness() {
        return maxSaplingSummerHardiness;
    }

    public boolean needsCanopySheltering() {
        return needsCanopySheltering;
    }

    //Add also sapling death for inadequate moisture/dryness of biome. There is no sheltering or protection for that.
    // Pohutukawa sapling, for example, can's handle dry biomes for too long.
    //Sapling can only survive based on proximity with water (another parameter, similar to the Weeping Willow one)

    public SummerHeat getMinSummerHeat() {return minSummerHeat;}

    public SummerHeat getMaxSummerHeat() {
        return maxSummerHeat;
    }

    public Biome.RainType getRestrictedRainType() {
        return restrictedRainType;
    }

    public boolean isSuitableSummerHeat(SummerHeat heat) {
        if (minSummerHeat != null && heat.ordinal() < minSummerHeat.ordinal()) {
            return false;
        }

        if (maxSummerHeat != null && heat.ordinal() > maxSummerHeat.ordinal()) {
            return false;
        }

        return true;
    }

    /*
    public boolean cantGrowInSwampAndRiverbank(Biome biomeType) {
        if (Biome.Category.SWAMP.getString(biomeType) || Biome.Category.RIVER.equals(biomeType)) {
            return false;
        }

        public boolean needsRiverBiomeOrNearWater (example WeepingWillow) {
        public boolean cannot grow in Beach
    }*/
}