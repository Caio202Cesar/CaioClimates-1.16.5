package com.caiocesarmods.caioclimates.Seasons.api;

import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;

public interface ISeasonData {
    float getSeason(SeasonalPhase phase);

    void setSeason(SeasonalPhase phase, float seasonalPhase);
}
