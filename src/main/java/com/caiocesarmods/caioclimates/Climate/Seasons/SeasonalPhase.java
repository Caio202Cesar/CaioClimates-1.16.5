package com.caiocesarmods.caioclimates.Climate.Seasons;

import java.util.Locale;

import static com.caiocesarmods.caioclimates.Climate.Seasons.SeasonCalendar.DAYS_PER_PHASE;

public enum SeasonalPhase {
    EARLY_SPRING,
    MID_SPRING,
    LATE_SPRING,

    EARLY_SUMMER,
    MID_SUMMER,
    LATE_SUMMER,

    EARLY_FALL,
    MID_FALL,
    LATE_FALL,

    EARLY_WINTER,
    MID_WINTER,
    LATE_WINTER;

    public static SeasonalPhase getPhase(long dayTime) {
        int day = SeasonCalendar.getDayOfYear(dayTime);
        int phase = day / DAYS_PER_PHASE;

        return values()[phase];
    }

    public Season getSeason() {
        switch (this) {
            case EARLY_SPRING:
            case MID_SPRING:
            case LATE_SPRING:
                return Season.SPRING;

            case EARLY_SUMMER:
            case MID_SUMMER:
            case LATE_SUMMER:
                return Season.SUMMER;

            case EARLY_FALL:
            case MID_FALL:
            case LATE_FALL:
                return Season.FALL;

            default:
                return Season.WINTER;
        }
    }

    public String getTranslationKey() {
        return "seasonal_phase." + name().toLowerCase(Locale.ROOT);
    }
}
