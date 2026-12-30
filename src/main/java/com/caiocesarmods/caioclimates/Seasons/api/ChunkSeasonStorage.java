package com.caiocesarmods.caioclimates.Seasons.api;

import net.minecraft.nbt.CompoundNBT;
import net.minecraft.nbt.INBT;
import net.minecraft.util.Direction;
import net.minecraftforge.common.capabilities.Capability;

import javax.annotation.Nullable;

public class ChunkSeasonStorage implements Capability.IStorage<IChunkSeasonData> {

    @Nullable
    @Override
    public INBT writeNBT(Capability<IChunkSeasonData> capability, IChunkSeasonData instance, Direction side) {

        CompoundNBT tag = new CompoundNBT();

        tag.putLong("Revision", instance.getRevision());

        return tag;
    }

    @Override
    public void readNBT(Capability<IChunkSeasonData> capability, IChunkSeasonData instance, Direction side, INBT nbt) {

        CompoundNBT tag = (CompoundNBT) nbt;

        instance.setRevision(tag.getLong("Revision"));
    }
}