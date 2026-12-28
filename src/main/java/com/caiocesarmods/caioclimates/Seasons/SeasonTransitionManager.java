package com.caiocesarmods.caioclimates.Seasons;

import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import net.minecraft.world.server.ServerWorld;

public class SeasonTransitionManager {

    public static boolean isSummerStageOutdated(SeasonalPhase phase, int zone) {
        switch (zone) {
            case 10:
            case 9:
                return phase.ordinal() >= SeasonalPhase.EARLY_WINTER.ordinal();

            case 8:
                return phase.ordinal() >= SeasonalPhase.LATE_FALL.ordinal();

            case 7:
            case 6:
            case 5:
                return phase.ordinal() >= SeasonalPhase.MID_FALL.ordinal();

            default:
                return phase.ordinal() >= SeasonalPhase.EARLY_FALL.ordinal();
        }
    }


   /*
    private static SeasonalPhase lastPhase;

    public static void tick(ServerWorld world) {
        SeasonalPhase current = SeasonalPhase.getPhase(world.getDayTime());

        if (world.getDimensionKey() != World.OVERWORLD) {
            return;
        }

        if (lastPhase == null) {
            lastPhase = current;
            return;
        }

        if (lastPhase != current) {
            onPhaseChanged(world, lastPhase, current);
            lastPhase = current;
        }
    }

    private static void processOutdatedSummerStage(ServerWorld world, int zone) {

        ServerChunkProvider chunkProvider = world.getChunkProvider();


    }

    private static void onPhaseChanged(ServerWorld world, SeasonalPhase previous, SeasonalPhase current) {

        if (previous == current)
            return;

        processOutdatedSummerStage(world, zone);

    }

    public static void synchronizeChunk(ServerWorld world, Chunk chunk) {

    }*/

}
