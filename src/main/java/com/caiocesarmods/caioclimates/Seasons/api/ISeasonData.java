package com.caiocesarmods.caioclimates.Seasons.api;

import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;

public interface ISeasonData {

    long getRevision();

    void incrementRevision();

    void load(long revision);
}
