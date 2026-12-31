package com.caiocesarmods.caioclimates.Climate.Seasons.api;

import com.caiocesarmods.caioclimates.Climate.Seasons.SeasonalPhase;
import net.minecraft.world.server.ServerWorld;

public class SeasonTransitionManager {
    private SeasonTransitionManager() {
    }

    public static boolean isSummerStageOutdated(SeasonalPhase phase, int zone) {
        switch (zone) {
            case 10:
            case 9: return phase.ordinal() >= SeasonalPhase.EARLY_WINTER.ordinal();
            case 8:
            case 7: return phase.ordinal() >= SeasonalPhase.LATE_FALL.ordinal();
            case 6:
            case 5: return phase.ordinal() >= SeasonalPhase.MID_FALL.ordinal();
            default:
                return phase.ordinal() >= SeasonalPhase.EARLY_FALL.ordinal();
        }
    }

    public static boolean isFallStageOutdated(SeasonalPhase phase, int zone) {
        switch (zone) {
            case 10:
            case 9: return phase.ordinal() >= SeasonalPhase.MID_WINTER.ordinal();
            case 8:
            case 7: return phase.ordinal() >= SeasonalPhase.EARLY_WINTER.ordinal();
            case 6:
            case 5: return phase.ordinal() >= SeasonalPhase.LATE_FALL.ordinal();
            default:
                return phase.ordinal() >= SeasonalPhase.MID_FALL.ordinal();
        }
    }

    public static boolean isWinterStageOutdated(SeasonalPhase phase, int zone) {
        switch (zone) {
            case 10:
            case 9:
            case 8: return phase.ordinal() > SeasonalPhase.EARLY_SPRING.ordinal();
            case 7:
            case 6: return phase.ordinal() >= SeasonalPhase.MID_SPRING.ordinal();
            case 5: return phase.ordinal() >= SeasonalPhase.LATE_SPRING.ordinal();
            default: return phase.ordinal() >= SeasonalPhase.EARLY_SUMMER.ordinal();
        }
    }

    public static void tick(ServerWorld world) {
        SeasonalPhase phase = SeasonalPhase.getPhase(world.getDayTime());

    }
}
