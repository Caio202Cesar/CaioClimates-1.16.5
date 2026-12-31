package com.caiocesarmods.caioclimates.Climate.Seasons;

import com.caiocesarmods.caioclimates.Climate.Seasons.api.ISeasonData;
import com.caiocesarmods.caioclimates.Climate.Seasons.api.SeasonStorage;
import com.caiocesarmods.caioclimates.Seasons.api.WorldSeasonData;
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
                new SeasonStorage(),
                WorldSeasonData::new
        );
    }
}
