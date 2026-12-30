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

public class SeasonDataProvider implements ICapabilitySerializable<INBT> {

    public static final ResourceLocation ID =
            new ResourceLocation(CaioClimates.MOD_ID, "season_data");

    private final WorldSeasonData instance = new WorldSeasonData();

    private final LazyOptional<ISeasonData> optional =
            LazyOptional.of(() -> instance);

    @Nonnull
    @Override
    public <T> LazyOptional<T> getCapability(@Nonnull Capability<T> cap, @Nullable Direction side) {
        return cap == SeasonCapability.SEASON_DATA ? optional.cast() : LazyOptional.empty();
    }

    @Override
    public INBT serializeNBT() {

        return SeasonCapability.SEASON_DATA
                .getStorage()
                .writeNBT(
                        SeasonCapability.SEASON_DATA,
                        instance,
                        null
                );
    }

    @Override
    public void deserializeNBT(INBT nbt) {

        SeasonCapability.SEASON_DATA
                .getStorage()
                .readNBT(
                        SeasonCapability.SEASON_DATA,
                        instance,
                        null,
                        nbt
                );
    }
}
