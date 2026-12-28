package com.caiocesarmods.caioclimates.Seasons;

import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateDeciduousLeaves;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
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

    public static void synchronizeChunk(ServerWorld world,
                                        Chunk chunk,
                                        SeasonalPhase phase) {

        ChunkPos chunkPos = chunk.getPos();

        int startX = chunkPos.getXStart();
        int startZ = chunkPos.getZStart();

        for (int localX = 0; localX < 16; localX++) {

            for (int localZ = 0; localZ < 16; localZ++) {

                int worldX = startX + localX;
                int worldZ = startZ + localZ;

                for (int y = 255; y >= 0; y--) {

                    BlockPos pos = new BlockPos(worldX, y, worldZ);

                    BlockState state = chunk.getBlockState(pos);

                    if (!(state.getBlock() instanceof LeavesBlock)) {

                    }
                    Block block = state.getBlock();

                    if (block instanceof TemperateDeciduousLeaves) {

                        ((TemperateDeciduousLeaves) block)
                                .synchronizeSeason(state, world, pos, phase);
                    }
                }
            }
        }
    }
}
