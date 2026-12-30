package com.caiocesarmods.caioclimates.Seasons.api;

import com.caiocesarmods.caioclimates.CaioClimates;
import com.caiocesarmods.caioclimates.event.PendingChunk;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CaioClimates.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class SeasonChunkLoadHandler {
    //private static int queuedChunks = 0;

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {

        if (!(event.getWorld() instanceof ServerWorld))
            return;

        if (!(event.getChunk() instanceof Chunk))
            return;

        ServerWorld world = (ServerWorld) event.getWorld();
        Chunk chunk = (Chunk) event.getChunk();

        if (world.getDimensionKey() != World.OVERWORLD)
            return;

        world.getCapability(SeasonCapability.SEASON_DATA).ifPresent(worldData -> {

            chunk.getCapability(ChunkSeasonCapability.CHUNK_SEASON_DATA).ifPresent(chunkData -> {

                if (chunkData.getRevision() == worldData.getRevision())
                    return;

                SeasonChunkSynchronizer.synchronize(world, chunk);

                chunkData.setRevision(worldData.getRevision());

                chunk.markDirty();
            });
        });

        //SeasonChunkQueue.add(new PendingChunk(world.getDimensionKey(), chunk.getPos()));

        /*
        queuedChunks++;

        if (queuedChunks % 100 == 0) {
            System.out.println("Queued = " + queuedChunks);
        }*/
    }
}
