package com.caiocesarmods.caioclimates.Climate.Seasons.api;

import com.caiocesarmods.caioclimates.Climate.Seasons.SeasonalPhase;

public interface ISeasonData {
    float getSeason(SeasonalPhase phase);

    float setSeason(SeasonalPhase phase, float seasonalPhase);
}
