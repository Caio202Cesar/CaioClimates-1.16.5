package com.caiocesarmods.caioclimates.Seasons;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.server.ServerWorld;

public class SeasonTransitionManager {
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

    private static int synchronizedChunks = 0;

    public static void synchronizeChunk(ServerWorld world, Chunk chunk, SeasonalPhase phase) {

        synchronizedChunks++;

        if (synchronizedChunks % 100 == 0) {
            System.out.println("Synchronized = " + synchronizedChunks);
        }

        ChunkPos chunkPos = chunk.getPos();

        int startX = chunkPos.getXStart();
        int startZ = chunkPos.getZStart();

        ChunkSection[] sections = chunk.getSections();

        for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {

            ChunkSection section = sections[sectionIndex];

            if (ChunkSection.isEmpty(section)) {
                continue;
            }

            int baseY = sectionIndex << 4; // sectionIndex * 16

            for (int localX = 0; localX < 16; localX++) {

                int worldX = startX + localX;

                for (int localZ = 0; localZ < 16; localZ++) {

                    int worldZ = startZ + localZ;

                    for (int localY = 0; localY < 16; localY++) {

                        int worldY = baseY + localY;

                        BlockPos pos = new BlockPos(worldX, worldY, worldZ);

                        BlockState state = world.getBlockState(pos);

                        Block block = state.getBlock();

                        BlockPos target = new BlockPos(410.700, 66, -333.371);

                        if (pos.equals(target)) {
                            throw new RuntimeException("Cheguei na folha verde");
                        }

                        ChunkPos targetChunk = new ChunkPos(target);

                        if (chunk.getPos().equals(targetChunk)) {
                            System.out.println("Estou sincronizando o chunk da folha.");
                        }

                        if (block instanceof ISeasonalLeaves) {

                            ((ISeasonalLeaves) block)
                                    .synchronizeSeason(state, world, pos, phase);
                        }
                    }
                }
            }
        }

        System.out.println("Finished " + chunk.getPos());
    }
}
