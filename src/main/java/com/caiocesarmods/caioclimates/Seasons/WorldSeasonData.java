package com.caiocesarmods.caioclimates.Seasons;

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

    public void updateSeason(SeasonalPhase newPhase) {

        if (phase != newPhase) {
            phase = newPhase;
            revision++;
        }
    }

    public void load(SeasonalPhase phase, long revision) {
        this.phase = phase;
        this.revision = revision;
    }
}
