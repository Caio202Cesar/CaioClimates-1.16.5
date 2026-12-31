package com.caiocesarmods.caioclimates.Climate.Seasons.api;

import com.caiocesarmods.caioclimates.Climate.Seasons.SeasonalPhase;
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

        float phase = SeasonalPhase.getPhase(world.getDayTime()).ordinal();

        world.getCapability(SeasonProvider.SEASON_CAPABILITY).ifPresent(data -> {

            for (SeasonalPhase seasonalPhase : SeasonalPhase.values()) {

                float current =
                        data.getSeason(seasonalPhase);

                float target = phase;

                float updated = approach(current, target);

                data.setSeason(seasonalPhase, updated);
            }

        });
    }

    public static float getSeason(ServerWorld world,
                                    SeasonalPhase phase) {

        return world.getCapability(SeasonProvider.SEASON_CAPABILITY)
                .map(data -> data.getSeason(phase))
                .orElse(0.0F);
    }

    private static float approach(float current,
                                  float target) {

        return current + (target - current) * CHANGE_RATE;
    }
}
