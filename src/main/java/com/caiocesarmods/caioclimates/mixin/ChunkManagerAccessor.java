package com.caiocesarmods.caioclimates.mixin;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import net.minecraft.world.server.ChunkHolder;
import net.minecraft.world.server.ChunkManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ChunkManager.class)
public interface ChunkManagerAccessor {

    @Accessor("loadedChunks")
    Long2ObjectLinkedOpenHashMap<ChunkHolder> getLoadedChunks();
}
