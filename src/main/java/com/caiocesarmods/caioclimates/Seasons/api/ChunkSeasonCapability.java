package com.caiocesarmods.caioclimates.Seasons.api;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.CapabilityManager;

public class ChunkSeasonCapability {

    @CapabilityInject(IChunkSeasonData.class)
    public static Capability<IChunkSeasonData> CHUNK_SEASON_DATA = null;

    public static void register() {
        CapabilityManager.INSTANCE.register(
                IChunkSeasonData.class,
                new ChunkSeasonStorage(),
                ChunkSeasonData::new
        );
    }
}
