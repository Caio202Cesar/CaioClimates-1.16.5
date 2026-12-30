package com.caiocesarmods.caioclimates.Seasons;

public interface ISeasonData {

    SeasonalPhase getPhase();

    void updateSeason(SeasonalPhase phase);

    long getRevision();

    void load(SeasonalPhase phase, long revision);
}
