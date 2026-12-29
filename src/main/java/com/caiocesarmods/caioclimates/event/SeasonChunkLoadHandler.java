package com.caiocesarmods.caioclimates.event;

import com.caiocesarmods.caioclimates.CaioClimates;
import com.caiocesarmods.caioclimates.Seasons.SeasonChunkQueue;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CaioClimates.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class SeasonChunkLoadHandler {
    private static int queuedChunks = 0;

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {


        if (!(event.getWorld() instanceof ServerWorld))
            return;

        if (!(event.getChunk() instanceof Chunk))
            return;

        Chunk chunk = (Chunk) event.getChunk();

        System.out.println("Queueing chunk " + chunk.getPos());

        ServerWorld world = (ServerWorld) event.getWorld();

        SeasonChunkQueue.add(new PendingChunk(world.getDimensionKey(), chunk.getPos()));

        queuedChunks++;

        if (queuedChunks % 100 == 0) {
            System.out.println("Queued = " + queuedChunks);
        }
    }
}
