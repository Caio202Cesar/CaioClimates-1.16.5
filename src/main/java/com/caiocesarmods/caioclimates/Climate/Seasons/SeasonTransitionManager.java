package com.caiocesarmods.caioclimates.Climate.Seasons;

import net.minecraft.world.server.ServerWorld;

import java.util.Random;

public class SeasonTransitionManager {
    private SeasonTransitionManager() {
    }

    public static boolean shouldAdvanceToFall(SeasonalPhase phase, int zone, Random random, boolean useRandomChance) {
        switch (zone) {
            case 10:
                return (phase == SeasonalPhase.LATE_FALL && chance(random, useRandomChance, 65))
                        || (phase.getSeason() == Season.WINTER && chance(random, useRandomChance, 5));

            case 9:
                return (phase == SeasonalPhase.LATE_FALL && chance(random, useRandomChance, 45))
                        || (phase.getSeason() == Season.WINTER && chance(random, useRandomChance, 5));

            case 8:
                return (phase == SeasonalPhase.MID_FALL && chance(random, useRandomChance, 45))
                        || (phase == SeasonalPhase.LATE_FALL && chance(random, useRandomChance, 25))
                        || (phase.getSeason() == Season.WINTER && chance(random, useRandomChance, 5));

            case 7:
                return (phase == SeasonalPhase.EARLY_FALL && chance(random, useRandomChance, 55))
                        || (phase == SeasonalPhase.MID_FALL && chance(random, useRandomChance, 25))
                        || (phase == SeasonalPhase.LATE_FALL && chance(random, useRandomChance, 15))
                        || (phase.getSeason() == Season.WINTER && chance(random, useRandomChance, 2))
                        ;

            case 6:
                return (phase == SeasonalPhase.EARLY_FALL && chance(random, useRandomChance, 35))
                        || (phase == SeasonalPhase.MID_FALL && chance(random, useRandomChance, 15))
                        || ((phase == SeasonalPhase.LATE_FALL || phase.getSeason() == Season.WINTER)
                        && chance(random, useRandomChance, 2));

            case 5:
                return (phase == SeasonalPhase.EARLY_FALL && chance(random, useRandomChance, 15))
                        || (phase == SeasonalPhase.MID_FALL && chance(random, useRandomChance, 5))
                        || ((phase == SeasonalPhase.LATE_FALL || phase.getSeason() == Season.WINTER)
                        && chance(random, useRandomChance, 2));

            case 4:
                return (phase == SeasonalPhase.EARLY_FALL && chance(random, useRandomChance, 5))
                        || ((phase == SeasonalPhase.MID_FALL || phase == SeasonalPhase.LATE_FALL || phase.getSeason() == Season.WINTER)
                        && chance(random, useRandomChance, 2));

            //Boreal
            default:
                return ((phase.getSeason() == Season.FALL || phase.getSeason() == Season.WINTER)
                        && chance(random, useRandomChance, 2));
        }
    }

    private static boolean chance(Random random, boolean useRandomChance, int odds) {

        return !useRandomChance || random.nextInt(odds) == 0;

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
