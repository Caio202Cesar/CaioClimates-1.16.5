package com.caiocesarmods.caioclimates.Climate.Seasons.api;

import com.caiocesarmods.caioclimates.CaioClimates;
import net.minecraft.nbt.INBT;
import net.minecraft.util.Direction;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
/*
public class SeasonProvider implements ICapabilitySerializable<INBT> {

    @CapabilityInject(ISeasonData.class)
    public static Capability<ISeasonData> SEASON_CAPABILITY = null;

    public static final ResourceLocation ID = new ResourceLocation(CaioClimates.MOD_ID, "season");

    private final ISeasonData instance = SEASON_CAPABILITY.getDefaultInstance();

    private final LazyOptional<ISeasonData> optional = LazyOptional.of(() -> instance);

    @Nonnull
    @Override
    public <T> LazyOptional<T> getCapability(@Nonnull Capability<T> cap, @Nullable Direction side) {

        return cap == SEASON_CAPABILITY ? optional.cast() : LazyOptional.empty();
    }

    @Override
    public INBT serializeNBT() {

        return SEASON_CAPABILITY.getStorage().writeNBT(SEASON_CAPABILITY, instance, null);
    }

    @Override
    public void deserializeNBT(INBT nbt) {

        SEASON_CAPABILITY.getStorage().readNBT(SEASON_CAPABILITY, instance, null, nbt);
    }

    public void invalidate() {
        optional.invalidate();
    }

    @SubscribeEvent
    public static void attachCapabilities(AttachCapabilitiesEvent<World> event) {

        if (!(event.getObject() instanceof ServerWorld)) {
            return;
        }

        ServerWorld world = (ServerWorld) event.getObject();

        if (world.getDimensionKey() != World.OVERWORLD) {
            return;
        }

        SeasonProvider provider = new SeasonProvider();

        event.addCapability(SeasonProvider.ID, provider);
        event.addListener(provider::invalidate);
    }
}*/