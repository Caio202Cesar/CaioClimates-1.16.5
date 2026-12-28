package com.caiocesarmods.caioclimates.Seasons;

public final class Calendar {
    public static int getDayOfYear(long dayTime) {
        return (int)((dayTime / 24000) % 96);
    }
}
