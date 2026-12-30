package com.caiocesarmods.caioclimates.Seasons.api;

public class ChunkSeasonData implements IChunkSeasonData {

    private long revision;

    @Override
    public long getRevision() {
        return revision;
    }

    @Override
    public void setRevision(long revision) {
        this.revision = revision;
    }
}
