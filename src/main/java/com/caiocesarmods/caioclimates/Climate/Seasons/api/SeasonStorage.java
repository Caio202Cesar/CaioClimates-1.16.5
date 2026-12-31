package com.caiocesarmods.caioclimates.Climate.Seasons.api;

import net.minecraft.nbt.CompoundNBT;
import net.minecraft.nbt.INBT;
import net.minecraft.util.Direction;
import net.minecraftforge.common.capabilities.Capability;

import javax.annotation.Nullable;

public class SeasonStorage implements Capability.IStorage<ISeasonData> {

    @Nullable
    @Override
    public INBT writeNBT(Capability<ISeasonData> capability, ISeasonData instance, Direction side) {

        CompoundNBT tag = new CompoundNBT();

        tag.putLong("Revision", instance.getRevision());

        return tag;
    }

    @Override
    public void readNBT(Capability<ISeasonData> capability, ISeasonData instance,
                        Direction side, INBT nbt) {

        CompoundNBT tag = (CompoundNBT) nbt;

        instance.load(tag.getLong("Revision"));
    }
}