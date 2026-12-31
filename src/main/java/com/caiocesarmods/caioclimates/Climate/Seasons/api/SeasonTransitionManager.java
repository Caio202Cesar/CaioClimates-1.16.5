package com.caiocesarmods.caioclimates.Climate.Seasons.api;

import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.Moisture.MoistureProvider;
import com.caiocesarmods.caioclimates.Climate.Seasons.ISeasonalLeaves;
import com.caiocesarmods.caioclimates.Climate.Seasons.SeasonalPhase;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.server.ServerWorld;

public class SeasonTransitionManager {
    private SeasonTransitionManager() {
    }

    public static boolean isSummerStageOutdated(SeasonalPhase phase, int zone) {
        switch (zone) {
            case 10:
            case 9:
                return phase.ordinal() >= SeasonalPhase.EARLY_WINTER.ordinal();

            case 8:
            case 7:
                return phase.ordinal() >= SeasonalPhase.LATE_FALL.ordinal();

            case 6:
            case 5:
                return phase.ordinal() >= SeasonalPhase.MID_FALL.ordinal();

            default:
                return phase.ordinal() >= SeasonalPhase.EARLY_FALL.ordinal();
        }
    }

    private static final float CHANGE_RATE = 0.05F;



    public static void tick(ServerWorld world) {

        SeasonalPhase phase = SeasonalPhase.getPhase(world.getDayTime());

        world.getCapability(MoistureProvider.MOISTURE_CAPABILITY).ifPresent(data -> {

            for (DroughtPattern pattern : DroughtPattern.values()) {

                float current =
                        data.getMoisture(pattern);

                float target =
                        pattern.getRainChance(phase);

                float updated =
                        approach(current, target);

                data.setMoisture(pattern, updated);
            }

        });
    }

    public static float getMoisture(ServerWorld world,
                                    DroughtPattern pattern) {

        return world.getCapability(MoistureProvider.MOISTURE_CAPABILITY)
                .map(data -> data.getMoisture(pattern))
                .orElse(0.0F);
    }

    private static float approach(float current,
                                  float target) {

        return current + (target - current) * CHANGE_RATE;
    }
}
