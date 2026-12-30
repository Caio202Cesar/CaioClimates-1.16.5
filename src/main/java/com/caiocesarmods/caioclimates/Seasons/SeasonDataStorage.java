package com.caiocesarmods.caioclimates.Seasons;

import net.minecraft.nbt.CompoundNBT;
import net.minecraft.nbt.INBT;
import net.minecraft.util.Direction;
import net.minecraftforge.common.capabilities.Capability;

import javax.annotation.Nullable;

public class SeasonDataStorage implements Capability.IStorage<ISeasonData> {

    @Nullable
    @Override
    public INBT writeNBT(Capability<ISeasonData> capability,
                         ISeasonData instance,
                         Direction side) {

        CompoundNBT tag = new CompoundNBT();

        tag.putLong("Revision", instance.getRevision());

        SeasonalPhase phase = instance.getPhase();
        if (phase != null) {
            tag.putString("Phase", phase.name());
        }

        return tag;
    }

    @Override
    public void readNBT(Capability<ISeasonData> capability,
                        ISeasonData instance,
                        Direction side,
                        INBT nbt) {

        CompoundNBT tag = (CompoundNBT) nbt;

        SeasonalPhase phase = null;
        if (tag.contains("Phase")) {
            phase = SeasonalPhase.valueOf(tag.getString("Phase"));
        }

        long revision = tag.getLong("Revision");

        // <-- aqui precisamos conversar
    }
}