package com.caiocesarmods.caioclimates.Climate.Seasons;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.server.ServerWorld;

public class SeasonalFoliageSynchronizer {
    private SeasonalFoliageSynchronizer() {}

    public static void synchronizeChunk(
            ServerWorld world,
            Chunk chunk) {

        SeasonalPhase phase =
                SeasonalPhase.getPhase(world.getDayTime());

        ChunkSection[] sections = chunk.getSections();

        ChunkPos chunkPos = chunk.getPos();

        for (int sectionIndex = 0;
             sectionIndex < sections.length;
             sectionIndex++) {

            ChunkSection section = sections[sectionIndex];

            if (section.isEmpty()) {
                continue;
            }

            int baseY = world.getHeight()
                    + sectionIndex * 16;

            for (int x = 0; x < 16; x++) {
                for (int y = 0; y < 16; y++) {
                    for (int z = 0; z < 16; z++) {

                        BlockState state =
                                section.getBlockState(x, y, z);

                        // Ignora ar e todos os blocos que não sejam
                        // folhas sazonais.
                        if (state.isAir()
                                || !(state.getBlock()
                                instanceof ISeasonalLeaves)) {
                            continue;
                        }

                        BlockPos pos = new BlockPos(
                                chunkPos.getRegionCoordX() + x,
                                baseY + y,
                                chunkPos.getRegionCoordZ() + z
                        );

                        ((ISeasonalLeaves) state.getBlock())
                                .synchronizeSeason(
                                        state,
                                        world,
                                        pos,
                                        phase
                                );
                    }
                }
            }
        }
    }
}
