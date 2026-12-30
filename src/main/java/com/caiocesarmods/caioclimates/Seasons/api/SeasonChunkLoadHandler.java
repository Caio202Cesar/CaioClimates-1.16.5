package com.caiocesarmods.caioclimates.Seasons.api;

import com.caiocesarmods.caioclimates.CaioClimates;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CaioClimates.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class SeasonChunkLoadHandler {

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {

        System.out.println("1 - ChunkEvent.Load");

        if (!(event.getWorld() instanceof ServerWorld)) {
            System.out.println("2 - No ServerWorld");
            return;
        }

        if (!(event.getChunk() instanceof Chunk)) {
            System.out.println("3 - Np Chunk");
            return;
        }

        ServerWorld world = (ServerWorld) event.getWorld();
        Chunk chunk = (Chunk) event.getChunk();

        System.out.println("4 - Chunk = " + chunk.getPos());

        if (world.getDimensionKey() != World.OVERWORLD)
            return;

        world.getCapability(SeasonCapability.SEASON_DATA).ifPresent(worldData -> {

            System.out.println("5 - World capability encontrada");

            LazyOptional<IChunkSeasonData> optional =
                    chunk.getCapability(ChunkSeasonCapability.CHUNK_SEASON_DATA);

            System.out.println("Chunk capability present = " + optional.isPresent());

            optional.ifPresent(chunkData -> {

                System.out.println("6 - Chunk capability encontrada");

                System.out.println("World revision = " + worldData.getRevision());
                System.out.println("Chunk revision = " + chunkData.getRevision());

                if (chunkData.getRevision() == worldData.getRevision())
                    return;

                SeasonalPhase phase = SeasonalPhase.getPhase(world.getDayTime());

                SeasonTransitionManager.synchronizeChunk(world, chunk, phase);

                chunkData.setRevision(worldData.getRevision());

                chunk.markDirty();
            });
        });
    }
}
