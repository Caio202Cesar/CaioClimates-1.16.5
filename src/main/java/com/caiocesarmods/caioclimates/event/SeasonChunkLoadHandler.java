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

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {

        System.out.println("Chunk loaded: " + event.getChunk().getPos());

        if (!(event.getWorld() instanceof ServerWorld))
            return;

        Chunk chunk = (Chunk) event.getChunk();

        SeasonChunkQueue.add(chunk.getPos());
    }
}
