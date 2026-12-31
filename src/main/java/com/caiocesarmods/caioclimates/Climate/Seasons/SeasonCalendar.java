package com.caiocesarmods.caioclimates.Climate.Seasons;

public final class SeasonCalendar {

    public static final int DAYS_PER_SEASON = 24;
    public static final int SEASONS = 4;
    public static final int DAYS_PER_YEAR = DAYS_PER_SEASON * SEASONS;
    public static final int PHASES_PER_SEASON = 3;
    public static final int DAYS_PER_PHASE = DAYS_PER_SEASON / PHASES_PER_SEASON;
    public static int getDayOfYear(long dayTime) {

        return (int)((dayTime / 24000) % DAYS_PER_YEAR);
    }
}
