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

                case SEMI_ARID:
                    return ClimateType.TROPICAL_SEMIARID;

                case ARID:
                    return ClimateType.TROPICAL_DESERT;

                default:
                    return null;
            }
        }

        SummerHeat summerHeat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));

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

                    case SEMI_ARID:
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

                    case SEMI_ARID:
                        return ClimateType.SEMIARID_SUBTROPICAL_MILD_SUMMER;

                    case ARID:
                        return ClimateType.ARID_SUBTROPICAL_MILD_SUMMER;

                    default:
                        return ClimateType.HUMID_SUBTROPICAL_OCEANIC;
                }
            }
        }

        return null;
    }
}

