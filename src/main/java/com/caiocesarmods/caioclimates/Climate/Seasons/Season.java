package com.caiocesarmods.caioclimates.Climate.Seasons;

import java.util.Locale;

public enum Season {
    SPRING,
    SUMMER,
    FALL,
    WINTER;

    public static Season getSeason(long dayTime) {
        int day = SeasonCalendar.getDayOfYear(dayTime);

            if (day < 24) {
                return SPRING;
            } else if (day < 48) {
                return SUMMER;
            } else if (day < 72) {
                return FALL;
            } else {
                return WINTER;
            }
    }

    public String getTranslationKey() {
        return "global_season." + name().toLowerCase(Locale.ROOT);
    }
}

