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
        System.out.println("Queue size = " + SeasonChunkQueue.size());

        if (event.phase != TickEvent.Phase.END)
            return;

        if (!(event.world instanceof ServerWorld))
            return;

        ServerWorld world = (ServerWorld) event.world;

        if (SeasonChunkQueue.isEmpty())
            return;

        PendingChunk pending = SeasonChunkQueue.poll();

        if (pending == null)
            return;

        if (pending.pos.x == -16 && pending.pos.z == -3) {
            System.out.println("Processing " + pending.pos);
        }

        if (!pending.dimension.equals(world.getDimensionKey()))
            return;

        Chunk chunk = world.getChunk(pending.pos.x, pending.pos.z);

        SeasonalPhase phase = SeasonalPhase.getPhase(world.getDayTime());

        SeasonTransitionManager.synchronizeChunk(world, chunk, phase);
    }
}
