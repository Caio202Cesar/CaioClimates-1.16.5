package com.caiocesarmods.caioclimates.Seasons.api;

import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;

public interface ISeasonData {

    SeasonalPhase getPhase();

    boolean updateSeason(SeasonalPhase newPhase);

    long getRevision();

    void load(long revision);
}
