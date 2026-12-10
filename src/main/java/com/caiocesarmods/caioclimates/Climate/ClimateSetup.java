package com.caiocesarmods.caioclimates.Climate;

import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPatternRegistry;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

public class ClimateSetup {
    public static ClimateType getClimateType(Biome biome, BlockPos pos, World world) {

        float biomeTemperature = biome.getTemperature(pos);
        DroughtPattern pattern = DroughtPatternRegistry.get(biome);

        SummerHeat summerHeat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));
        boolean tundraSummer = summerHeat == SummerHeat.TUNDRA_COLD;
        boolean polarSummer = summerHeat == SummerHeat.ICY;
        boolean nonPolarClimate = !tundraSummer && !polarSummer;

        if (nonPolarClimate) {
            // NETHER CLIMATES
            if (biomeTemperature > 1.99F) {
                return ClimateType.HELLISH;
            }

            // TROPICAL CLIMATES
            if (biomeTemperature > 0.9F) {

                if (pattern == null) {
                    return ClimateType.TROPICAL_RAINFOREST;
                }

                switch (pattern) {

                    case DRY_SUMMER:
                    case DRY_WINTER:
                    case DRY_SPRING:
                        return ClimateType.TROPICAL_SAVANNA;

                    case SEMI_ARID_SUMMER_RAIN:
                    case SEMI_ARID_WINTER_RAIN:
                        return ClimateType.TROPICAL_SEMIARID;

                    case ARID:
                        return ClimateType.TROPICAL_DESERT;

                    default:
                        return null;
                }
            }

            // SUBTROPICAL CLIMATES
            if (biomeTemperature > 0.8F) {
                boolean hotSummer = summerHeat == SummerHeat.SCORCHING
                        || summerHeat == SummerHeat.VERY_HOT || summerHeat == SummerHeat.HOT;

                if (pattern == null) {
                    return hotSummer ? ClimateType.HUMID_SUBTROPICAL_HOT_SUMMER : ClimateType.HUMID_SUBTROPICAL_OCEANIC;
                }

                if (hotSummer) {
                    switch (pattern) {

                        case DRY_SUMMER:
                            return ClimateType.MEDITERRANEAN_SUBTROPICAL_HOT_SUMMER;

                        case SEMI_ARID_SUMMER_RAIN:
                        case SEMI_ARID_WINTER_RAIN:
                            return ClimateType.SEMIARID_SUBTROPICAL_HOT_SUMMER;

                        case ARID:
                            return ClimateType.ARID_SUBTROPICAL_HOT_SUMMER;

                        default:
                            return ClimateType.HUMID_SUBTROPICAL_HOT_SUMMER;
                    }

                } else {

                    switch (pattern) {

                        case DRY_SUMMER:
                            return ClimateType.MEDITERRANEAN_SUBTROPICAL_OCEANIC;

                        case SEMI_ARID_SUMMER_RAIN:
                        case SEMI_ARID_WINTER_RAIN:
                            return ClimateType.SEMIARID_SUBTROPICAL_MILD_SUMMER;

                        case ARID:
                            return ClimateType.ARID_SUBTROPICAL_MILD_SUMMER;

                        default:
                            return ClimateType.HUMID_SUBTROPICAL_OCEANIC;
                    }
                }
            }

            // TEMPERATE CLIMATES
            if (biomeTemperature > 0.65F) {
                boolean hotSummer = summerHeat == SummerHeat.SCORCHING
                        || summerHeat == SummerHeat.VERY_HOT || summerHeat == SummerHeat.HOT;

                if (pattern == null) {
                    return hotSummer ? ClimateType.HUMID_TEMPERATE_HOT_SUMMER : ClimateType.HUMID_TEMPERATE_OCEANIC;
                }

                if (hotSummer) {
                    switch (pattern) {

                        case DRY_SUMMER:
                            return ClimateType.MEDITERRANEAN_TEMPERATE_HOT_SUMMER;

                        case SEMI_ARID_SUMMER_RAIN:
                        case SEMI_ARID_WINTER_RAIN:
                            return ClimateType.SEMIARID_TEMPERATE_HOT_SUMMER;

                        case ARID:
                            return ClimateType.ARID_TEMPERATE_HOT_SUMMER;

                        default:
                            return ClimateType.HUMID_TEMPERATE_HOT_SUMMER;
                    }

                } else {

                    switch (pattern) {

                        case DRY_SUMMER:
                            return ClimateType.MEDITERRANEAN_TEMPERATE_OCEANIC;

                        case SEMI_ARID_SUMMER_RAIN:
                        case SEMI_ARID_WINTER_RAIN:
                            return ClimateType.SEMIARID_TEMPERATE_MILD_SUMMER;

                        case ARID:
                            return ClimateType.ARID_TEMPERATE_MILD_SUMMER;

                        default:
                            return ClimateType.HUMID_TEMPERATE_OCEANIC;
                    }
                }
            }

            // COLD TEMPERATE (CONTINENTAL) CLIMATES
            if (biomeTemperature > 0.4F) {
                boolean hotSummer = summerHeat == SummerHeat.SCORCHING
                        || summerHeat == SummerHeat.VERY_HOT || summerHeat == SummerHeat.HOT;

                if (pattern == null) {
                    return hotSummer ? ClimateType.HUMID_CONTINENTAL_HOT_SUMMER : ClimateType.HUMID_CONTINENTAL_HEMIBOREAL;
                }

                if (hotSummer) {
                    switch (pattern) {

                        case DRY_SUMMER:
                            return ClimateType.MEDITERRANEAN_CONTINENTAL_HOT_SUMMER;

                        case SEMI_ARID_SUMMER_RAIN:
                        case SEMI_ARID_WINTER_RAIN:
                            return ClimateType.SEMIARID_CONTINENTAL_HOT_SUMMER;

                        case ARID:
                            return ClimateType.ARID_CONTINENTAL_HOT_SUMMER;

                        default:
                            return ClimateType.HUMID_CONTINENTAL_HOT_SUMMER;
                    }

                } else {

                    switch (pattern) {

                        case DRY_SUMMER:
                            return ClimateType.MEDITERRANEAN_CONTINENTAL_HEMIBOREAL;

                        case SEMI_ARID_SUMMER_RAIN:
                        case SEMI_ARID_WINTER_RAIN:
                            return ClimateType.SEMIARID_CONTINENTAL_HEMIBOREAL;

                        case ARID:
                            return ClimateType.ARID_CONTINENTAL_HEMIBOREAL;

                        default:
                            return ClimateType.HUMID_CONTINENTAL_HEMIBOREAL;
                    }
                }
            }

            // BOREAL CLIMATES
            if (biomeTemperature > 0.2F) {
                return ClimateType.TAIGA;
            }

            // SNOWY TAIGA
            if (biomeTemperature > 0.15F) {
                return ClimateType.TAIGA_SNOWY;
            }
        }

        // TUNDRA
        if (tundraSummer) {
            if (biomeTemperature > 0.65F) {
                return ClimateType.MESOTHERMAL_TUNDRA;
            }

            else if (biomeTemperature < 0.64F) {
                return ClimateType.MICROTHERMAL_TUNDRA;
            }
        }

        return ClimateType.ICE_CAP;
    }
}

