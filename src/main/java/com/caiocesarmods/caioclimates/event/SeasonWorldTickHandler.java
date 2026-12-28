package com.caiocesarmods.caioclimates.event;

import com.caiocesarmods.caioclimates.CaioClimates;
import com.caiocesarmods.caioclimates.Seasons.SeasonChunkQueue;
import com.caiocesarmods.caioclimates.Seasons.SeasonTransitionManager;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CaioClimates.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class SeasonWorldTickHandler {

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {

        System.out.println("World Tick");

        if (event.phase != TickEvent.Phase.END)
            return;

        if (!(event.world instanceof ServerWorld))
            return;

        ServerWorld world = (ServerWorld) event.world;

        if (SeasonChunkQueue.isEmpty())
            return;

        ChunkPos pos = SeasonChunkQueue.poll();

        if (pos == null)
            return;

        if (!world.chunkExists(pos.x, pos.z))
            return;

        Chunk chunk = world.getChunk(pos.x, pos.z);

        SeasonalPhase phase = SeasonalPhase.getPhase(world.getDayTime());

        SeasonTransitionManager.synchronizeChunk(world, chunk, phase);
    }
}
