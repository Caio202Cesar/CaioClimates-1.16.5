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

    private float earlySpring;
    private float midSpring;
    private float lateSpring;

    private float earlySummer;
    private float midSummer;
    private float lateSummer;

    private float earlyFall;
    private float midFall;
    private float lateFall;

    private float earlyWinter;
    private float midWinter;
    private float lateWinter;

    void seasonalPhase(
            float earlySpring,
            float midSpring,
            float lateSpring,
            float earlySummer,
            float midSummer,
            float lateSummer,
            float earlyFall,
            float midFall,
            float lateFall,
            float earlyWinter,
            float midWinter,
            float lateWinter
    ) {
        this.earlySpring = earlySpring;
        this.midSpring = midSpring;
        this.lateSpring = lateSpring;

        this.earlySummer = earlySummer;
        this.midSummer = midSummer;
        this.lateSummer = lateSummer;

        this.earlyFall = earlyFall;
        this.midFall = midFall;
        this.lateFall = lateFall;

        this.earlyWinter = earlyWinter;
        this.midWinter = midWinter;
        this.lateWinter = lateWinter;
    }

    public float getSeasonPhase(SeasonalPhase phase) {

        switch (phase) {

            case EARLY_SPRING:
                return earlySpring;

            case MID_SPRING:
                return midSpring;

            case LATE_SPRING:
                return lateSpring;

            case EARLY_SUMMER:
                return earlySummer;

            case MID_SUMMER:
                return midSummer;

            case LATE_SUMMER:
                return lateSummer;

            case EARLY_FALL:
                return earlyFall;

            case MID_FALL:
                return midFall;

            case LATE_FALL:
                return lateFall;

            case EARLY_WINTER:
                return earlyWinter;

            case MID_WINTER:
                return midWinter;

            case LATE_WINTER:
                return lateWinter;

            default:
                return 0.0F;
        }
    }

    public String getTranslationKey() {
        return "seasonal_phase." + name().toLowerCase(Locale.ROOT);
    }
}
