package com.caiocesarmods.caioclimates.event;

import net.minecraft.util.RegistryKey;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;

public class PendingChunk {
    public final RegistryKey<World> dimension;
    public final ChunkPos pos;

    public PendingChunk(RegistryKey<World> dimension, ChunkPos pos) {
        this.dimension = dimension;
        this.pos = pos;
    }
}
