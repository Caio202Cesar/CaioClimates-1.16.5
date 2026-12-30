package com.caiocesarmods.caioclimates.Seasons.api;

import com.caiocesarmods.caioclimates.CaioClimates;
import net.minecraft.nbt.INBT;
import net.minecraft.util.Direction;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class ChunkSeasonProvider implements ICapabilitySerializable<INBT> {

    public static final ResourceLocation ID =
            new ResourceLocation(CaioClimates.MOD_ID, "chunk_season");

    private final IChunkSeasonData instance =
            ChunkSeasonCapability.CHUNK_SEASON_DATA.getDefaultInstance();

    private final LazyOptional<IChunkSeasonData> optional =
            LazyOptional.of(() -> instance);

    @Nonnull
    @Override
    public <T> LazyOptional<T> getCapability(@Nonnull Capability<T> cap,
                                             @Nullable Direction side) {

        return cap == ChunkSeasonCapability.CHUNK_SEASON_DATA
                ? optional.cast()
                : LazyOptional.empty();
    }

    @Override
    public INBT serializeNBT() {

        return ChunkSeasonCapability.CHUNK_SEASON_DATA
                .getStorage()
                .writeNBT(
                        ChunkSeasonCapability.CHUNK_SEASON_DATA,
                        instance,
                        null
                );
    }

    @Override
    public void deserializeNBT(INBT nbt) {

        ChunkSeasonCapability.CHUNK_SEASON_DATA
                .getStorage()
                .readNBT(
                        ChunkSeasonCapability.CHUNK_SEASON_DATA,
                        instance,
                        null,
                        nbt
                );
    }

    public void invalidate() {
        optional.invalidate();
    }
}
