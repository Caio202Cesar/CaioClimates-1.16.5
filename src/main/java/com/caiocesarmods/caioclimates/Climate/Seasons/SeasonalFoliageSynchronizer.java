package com.caiocesarmods.caioclimates.Climate.Seasons;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.server.ServerWorld;

public class SeasonalFoliageSynchronizer {
    private SeasonalFoliageSynchronizer() {}

    public static void synchronizeChunk(ServerWorld world, Chunk chunk) {

        int scannedSections = 0;
        int seasonalBlocks = 0;
        int changedBlocks = 0;

        SeasonalPhase phase =
                SeasonalPhase.getPhase(world.getDayTime());

        ChunkSection[] sections = chunk.getSections();

        ChunkPos chunkPos = chunk.getPos();

        for (int sectionIndex = 0;
             sectionIndex < sections.length;
             sectionIndex++) {

            ChunkSection section = sections[sectionIndex];

            // Algumas posições do array podem ser null.
            if (section == null || section.isEmpty()) {
                continue;
            }

            scannedSections++;

            // No Overworld 1.16.5, a primeira seção começa em Y=0.
            int baseY = sectionIndex * 16;

            for (int x = 0; x < 16; x++) {
                for (int y = 0; y < 16; y++) {
                    for (int z = 0; z < 16; z++) {

                        BlockState state =
                                section.getBlockState(x, y, z);

                        if (state.isAir() ||
                                !(state.getBlock() instanceof ISeasonalLeaves)) {
                            continue;
                        }

                        seasonalBlocks++;

                        BlockPos pos = new BlockPos(
                                chunkPos.x * 16 + x,
                                baseY + y,
                                chunkPos.z * 16 + z
                        );

                        BlockState oldState = state;

                        ISeasonalLeaves leaves =
                                (ISeasonalLeaves) state.getBlock();

                        leaves.synchronizeSeason(
                                state,
                                world,
                                pos,
                                phase
                        );

                        if (!world.getBlockState(pos).equals(oldState)) {
                            changedBlocks++;
                        }
                    }
                }
            }
        }

        // Exibe um único relatório por chunk.
        System.out.println(
                "[SeasonSync] Chunk " + chunkPos +
                        " | Phase: " + phase +
                        " | Sections: " + scannedSections +
                        " | Seasonal blocks: " + seasonalBlocks +
                        " | Changed: " + changedBlocks
        );
    }
}
