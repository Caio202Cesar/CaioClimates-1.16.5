package com.caiocesarmods.caioclimates.Seasons.api;

import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;

public class WorldSeasonData implements ISeasonData {

    private SeasonalPhase phase;
    private long revision;

    @Override
    public SeasonalPhase getPhase() {
        return phase;
    }

    @Override
    public long getRevision() {
        return revision;
    }

    @Override
    public boolean updateSeason(SeasonalPhase newPhase) {

        if (phase == null) {
            phase = newPhase;
            return false;
        }

        if (phase != newPhase) {
            phase = newPhase;
            revision++;
            return true;
        }

        return false;
    }

    public void load(long revision) {
        this.revision = revision;
    }
}
