package com.caiocesarmods.caioclimates.Climate.Seasons.api;

import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Climate.Seasons.SeasonalPhase;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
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

    public static boolean isFallStageOutdated(SeasonalPhase phase, int zone) {
        switch (zone) {
            case 10:
            case 9:
                return phase.ordinal() >= SeasonalPhase.MID_WINTER.ordinal();

            case 8:
            case 7:
                return phase.ordinal() >= SeasonalPhase.EARLY_WINTER.ordinal();

            case 6:
            case 5:
                return phase.ordinal() >= SeasonalPhase.LATE_FALL.ordinal();

            default:
                return phase.ordinal() >= SeasonalPhase.MID_FALL.ordinal();
        }
    }

    public static boolean isWinterStageOutdated(SeasonalPhase phase, int zone) {
        switch (zone) {
            case 10:
            case 9:
            case 8:
                return phase.ordinal() > SeasonalPhase.EARLY_SPRING.ordinal();

            case 7:
            case 6:
                return phase.ordinal() >= SeasonalPhase.MID_SPRING.ordinal();

            case 5:
                return phase.ordinal() >= SeasonalPhase.LATE_SPRING.ordinal();

            default:
                return phase.ordinal() >= SeasonalPhase.EARLY_SUMMER.ordinal();
        }
    }

    @Override
    public void synchronizeSeason(BlockState state, ServerWorld world,
                                  BlockPos pos, SeasonalPhase phase) {

        int zone = HardinessZones.getZone(world, pos);
        Block currentBlock = state.getBlock();

        // SUMMER -> FALL or WINTER
        if (isSummerLeaves(currentBlock)) {

            if (SeasonTransitionManager.isFallStageOutdated(phase, zone)) {
                replaceLeaves(state, world, pos, getWinterLeaves(currentBlock));
                return;
            }

            if (SeasonTransitionManager.isSummerStageOutdated(phase, zone)) {
                replaceLeaves(state, world, pos, getFallLeaves(currentBlock));
            }

            return;
        }

        // FALL -> WINTER
        if (isFallLeaves(currentBlock)) {

            if (SeasonTransitionManager.isFallStageOutdated(phase, zone)) {
                replaceLeaves(state, world, pos, getWinterLeaves(currentBlock));
            }

            return;
        }

        // WINTER -> SUMMER
        if (isWinterLeaves(currentBlock)) {

            if (SeasonTransitionManager.isWinterStageOutdated(phase, zone)) {
                replaceLeaves(state, world, pos, getSummerLeaves(currentBlock));
            }
        }
    }

    @Unique
    private void replaceLeaves(BlockState state, ServerWorld world,
                               BlockPos pos, Block replacement) {

        world.setBlockState(pos, replacement.getDefaultState()
                .with(DISTANCE, state.get(DISTANCE))
                .with(PERSISTENT, state.get(PERSISTENT)), 3);
    }

    public static void tick(ServerWorld world) {

        SeasonalPhase  phase = SeasonalPhase.getPhase(world.getDayTime());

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
