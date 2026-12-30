package com.caiocesarmods.caioclimates.Seasons.api;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.CapabilityManager;

public class SeasonCapability {

    @CapabilityInject(ISeasonData.class)
    public static Capability<ISeasonData> SEASON_DATA = null;

    private SeasonCapability() {
    }

    public static void register() {
        CapabilityManager.INSTANCE.register(
                ISeasonData.class,
                new SeasonDataStorage(),
                WorldSeasonData::new
        );
    }
}
