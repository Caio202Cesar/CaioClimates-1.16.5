package com.caiocesarmods.caioclimates.Seasons.api;

import com.caiocesarmods.caioclimates.CaioClimates;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import com.caiocesarmods.caioclimates.mixin.ChunkManagerAccessor;
import com.mojang.datafixers.util.Either;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import net.minecraft.util.RegistryKey;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.server.ChunkHolder;
import net.minecraft.world.server.ChunkManager;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;

@Mod.EventBusSubscriber(modid = CaioClimates.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class SeasonTransitionHandler {
    private static final Map<RegistryKey<World>, SeasonalPhase> LAST_PHASE = new HashMap<>();

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {

        if (event.phase != TickEvent.Phase.END)
            return;

        if (!(event.world instanceof ServerWorld))
            return;

        ServerWorld world = (ServerWorld) event.world;

        if (world.getDimensionKey() != World.OVERWORLD)
            return;

        SeasonalPhase currentPhase = SeasonalPhase.getPhase(world.getDayTime());

        SeasonalPhase previousPhase = LAST_PHASE.get(world.getDimensionKey());

        if (previousPhase == null) {
            LAST_PHASE.put(world.getDimensionKey(), currentPhase);
            return;
        }

        if (previousPhase == currentPhase)
            return;

        LAST_PHASE.put(world.getDimensionKey(), currentPhase);

        SeasonManager.notifySeasonChanged(world);

        onSeasonChanged(world, previousPhase, currentPhase);
    }

    private static void onSeasonChanged(ServerWorld world,
                                        SeasonalPhase previousPhase,
                                        SeasonalPhase currentPhase) {

        System.out.println("Season changed: "
                + previousPhase + " -> " + currentPhase);

        ChunkManager manager = world.getChunkProvider().chunkManager;

        Long2ObjectLinkedOpenHashMap<ChunkHolder> loadedChunks =
                ((ChunkManagerAccessor) manager).getLoadedChunks();

        int holders = loadedChunks.size();
        int queued = 0;

        for (ChunkHolder holder : loadedChunks.values()) {

            Either<Chunk, ChunkHolder.IChunkLoadingError> either =
                    holder.getBorderFuture().getNow(null);

            if (either == null) {
                continue;
            }

            Chunk chunk = either.left().orElse(null);

            if (chunk == null) {
                continue;
            }

            queued++; // <-- faltou isto
        }

        System.out.println("Loaded holders = " + holders
                + ", queued = " + queued); // <-- e isto
    }

    public static void forceSeasonChange(ServerWorld world) {

        SeasonalPhase current =
                SeasonalPhase.getPhase(world.getDayTime());

        SeasonalPhase previous =
                LAST_PHASE.get(world.getDimensionKey());

        if (current == previous) {
            return;
        }

        LAST_PHASE.put(world.getDimensionKey(), current);

        SeasonManager.notifySeasonChanged(world);

        onSeasonChanged(world, previous, current);
    }
}
