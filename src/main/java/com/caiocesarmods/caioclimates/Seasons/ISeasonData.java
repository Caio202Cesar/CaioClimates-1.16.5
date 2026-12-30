package com.caiocesarmods.caioclimates.Seasons;

public interface ISeasonData {

    SeasonalPhase getPhase();

    boolean updateSeason(SeasonalPhase newPhase);

    long getRevision();

    void load(long revision);
}
