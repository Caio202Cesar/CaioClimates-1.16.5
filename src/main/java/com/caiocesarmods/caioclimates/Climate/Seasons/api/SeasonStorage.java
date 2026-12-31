package com.caiocesarmods.caioclimates.Climate.Seasons.api;

import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.Seasons.SeasonalPhase;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.nbt.INBT;
import net.minecraft.util.Direction;
import net.minecraftforge.common.capabilities.Capability;

import javax.annotation.Nullable;

/*
public class SeasonStorage implements Capability.IStorage<ISeasonData> {

    @Nullable
    @Override
    public INBT writeNBT(Capability<ISeasonData> capability, ISeasonData instance, Direction side) {
        CompoundNBT nbt = new CompoundNBT();

        for (SeasonalPhase phase : SeasonalPhase.values()) {
            nbt.putFloat(phase.name(), instance.getSeason(phase));
        }

        return nbt;
    }

    @Override
    public void readNBT(Capability<ISeasonData> capability, ISeasonData instance, Direction side, INBT nbt) {

        if (!(nbt instanceof CompoundNBT)) {
            return;
        }

        CompoundNBT compound = (CompoundNBT) nbt;

        for (SeasonalPhase phase : SeasonalPhase.values()) {
            instance.setSeason(
                    phase,
                    compound.getFloat(phase.name())
            );
        }
    }
}*/