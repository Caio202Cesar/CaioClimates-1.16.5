package com.caiocesarmods.caioclimates.Climate.Seasons;

import com.caiocesarmods.caioclimates.CaioClimates;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.IChunk;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.world.ChunkWatchEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = CaioClimates.MOD_ID)
public class SeasonalFoliageEvents {

    private static final Map<UUID, ChunkPos> LAST_PLAYER_CHUNK = new HashMap<>();

    private static final Map<ServerWorld, SeasonalPhase> LAST_WORLD_PHASE = new HashMap<>();

    private SeasonalFoliageEvents() {}

    // Detecta quando o jogador começa a acompanhar um chunk.
    @SubscribeEvent
    public static void onChunkWatch(ChunkWatchEvent.Watch event) {

        ServerPlayerEntity player = event.getPlayer();

        ServerWorld world = player.getServerWorld();

        if (world.getDimensionKey() != World.OVERWORLD) {
            return;
        }

        ChunkPos chunkPos = event.getPos();

        Chunk chunk = world.getChunk(chunkPos.x, chunkPos.z);

        SeasonalFoliageSynchronizer.synchronizeChunk(world, chunk);
    }

    // Detecta quando o jogador entra em outro chunk.
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {

        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        if (!(event.player instanceof ServerPlayerEntity)) {
            return;
        }

        ServerPlayerEntity player = (ServerPlayerEntity) event.player;

        ServerWorld world = player.getServerWorld();

        if (world.getDimensionKey() != World.OVERWORLD) {
            return;
        }

        ChunkPos currentPos = new ChunkPos(player.getPosition());

        UUID playerId = player.getUniqueID();

        SeasonalPhase currentPhase =
                SeasonalPhase.getPhase(world.getDayTime());

        ChunkPos previousPos = LAST_PLAYER_CHUNK.get(playerId);

        SeasonalPhase previousPhase =
                LAST_WORLD_PHASE.get(world);

        boolean changedChunk =
                previousPos == null || !previousPos.equals(currentPos);

        boolean changedPhase =
                previousPhase == null || previousPhase != currentPhase;

        if (!changedChunk && !changedPhase) {
            return;
        }

        LAST_PLAYER_CHUNK.put(playerId, currentPos);
        LAST_WORLD_PHASE.put(world, currentPhase);

        synchronizeRegion(world, currentPos);
    }

    // Evita manter jogadores desconectados no mapa.
    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {

        LAST_PLAYER_CHUNK.remove(event.getPlayer().getUniqueID());
    }

    private static final int SYNC_RADIUS = 2;

    private static void synchronizeRegion(
            ServerWorld world,
            ChunkPos center) {

        for (int x = -SYNC_RADIUS; x <= SYNC_RADIUS; x++) {
            for (int z = -SYNC_RADIUS; z <= SYNC_RADIUS; z++) {

                int chunkX = center.x + x;
                int chunkZ = center.z + z;

                // Busca somente chunks FULL que já estejam carregados.
                IChunk loadedChunk = world.getChunkProvider().getChunk(
                        chunkX,
                        chunkZ,
                        ChunkStatus.FULL,
                        false
                );

                if (!(loadedChunk instanceof Chunk)) {
                    continue;
                }

                SeasonalFoliageSynchronizer.synchronizeChunk(
                        world,
                        (Chunk) loadedChunk
                );
            }
        }
    }
}
