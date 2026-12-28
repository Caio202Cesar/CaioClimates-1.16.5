package com.caiocesarmods.caioclimates.event;

import com.caiocesarmods.caioclimates.CaioClimates;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CaioClimates.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class SeasonChunkLoadHandler {
    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        if (!(event.getWorld() instanceof ServerWorld))
            return;

        ServerWorld world = (ServerWorld) event.getWorld();

        SeasonalPhase phase = SeasonalPhase.getPhase(world.getDayTime());

        Chunk chunk = (Chunk) event.getChunk();

    }

    private static void synchronizeChunk(ServerWorld world, Chunk chunk, SeasonalPhase phase) {

    }
}
