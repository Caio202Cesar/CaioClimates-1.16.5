package com.caiocesarmods.caioclimates.Climate.Winter;

import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Climate.Seasons.Season;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;

public class SnowMeltHandler {

    public static boolean shouldMelt(ServerWorld world, BlockPos pos) {
        Season currentSeason = Season.getSeason(world.getDayTime());

        SummerHeat summerHeat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));

        Biome biome = world.getBiome(pos);
        float temperature = biome.getTemperature(pos);

        boolean iceCapClimate = temperature < 0.0F && summerHeat == SummerHeat.ICY;
        boolean taigaClimate = temperature < 0.4F;
        boolean mesothermalClimate = temperature >= 0.7F;
        boolean transitionalSeason = currentSeason == Season.SPRING || currentSeason == Season.FALL;

        //If it is not raining
        if (!world.isRaining()) {
            if (currentSeason == Season.SUMMER && !iceCapClimate) {
                return true;
            }
            else if (transitionalSeason && !iceCapClimate && !taigaClimate) {
                return true;
            }

            else if (currentSeason == Season.WINTER && mesothermalClimate) {
                return true;
            }

            return false;
        }

        // If precipitation at this location is snow,
        // existing snow should remain.
        if (SnowfallHandler.shouldSnow(biome, pos, world)) {
            return false;
        }

        // Local precipitation is rain.
        return true;
    }
}
