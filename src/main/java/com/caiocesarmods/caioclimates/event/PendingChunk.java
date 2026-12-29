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

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof PendingChunk))
            return false;

        PendingChunk other = (PendingChunk) obj;

        return dimension.equals(other.dimension)
                && pos.equals(other.pos);
    }

    @Override
    public int hashCode() {
        return 31 * dimension.hashCode() + pos.hashCode();
    }
}
