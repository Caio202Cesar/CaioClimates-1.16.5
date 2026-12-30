package com.caiocesarmods.caioclimates.Seasons.api;

import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;

public class WorldSeasonData implements ISeasonData {

    private long revision;

    @Override
    public long getRevision() {
        return revision;
    }

    @Override
    public void incrementRevision() {
        revision++;
    }

    public void load(long revision) {
        this.revision = revision;
    }
}
