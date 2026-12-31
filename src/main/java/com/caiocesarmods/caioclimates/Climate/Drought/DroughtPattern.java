package com.caiocesarmods.caioclimates.Climate.Drought;

import com.caiocesarmods.caioclimates.Climate.Seasons.SeasonalPhase;

public enum DroughtPattern {

    /*
    //Similar to Koopen's Am climate
    TROPICAL_RAINFOREST_DROUGHT(
            // SPRING
            1.00F,  // EARLY_SPRING
            0.97F,  // MID_SPRING
            0.75F,  // LATE_SPRING

            // SUMMER
            0.10F,  // EARLY_SUMMER
            0.05F,  // MID_SUMMER
            0.15F,  // LATE_SUMMER

            // FALL
            0.85F,  // EARLY_FALL
            0.99F,  // MID_FALL
            1.00F,  // LATE_FALL

            // WINTER
            1.00F,  // EARLY_WINTER
            1.00F,  // MID_WINTER
            1.00F   // LATE_WINTER
    ),*/

    //Mediterranean and summer-dry tropical wet-dry climate (ex.: Dunas Restinga)
    DRY_SUMMER(
            // SPRING
            0.75F,  // EARLY_SPRING
            0.20F,  // MID_SPRING
            0.05F,  // LATE_SPRING

            // SUMMER
            0.02F,  // EARLY_SUMMER
            0.01F,  // MID_SUMMER
            0.02F,  // LATE_SUMMER

            // FALL
            0.27F,  // EARLY_FALL
            0.85F,  // MID_FALL
            0.90F,  // LATE_FALL

            // WINTER
            1.00F,  // EARLY_WINTER
            1.00F,  // MID_WINTER
            1.00F   // LATE_WINTER
    ),

    //Savannas
    DRY_WINTER(
            // SPRING
            0.38F,  // EARLY_SPRING
            0.97F,  // MID_SPRING
            1.00F,  // LATE_SPRING

            // SUMMER
            1.00F,  // EARLY_SUMMER
            1.00F,  // MID_SUMMER
            1.00F,  // LATE_SUMMER

            // FALL
            0.83F,  // EARLY_FALL
            0.25F,  // MID_FALL
            0.05F,  // LATE_FALL

            // WINTER
            0.01F,  // EARLY_WINTER
            0.00F,  // MID_WINTER
            0.02F   // LATE_WINTER
    ),

    //Exclusive for Cocal Forest (transition from As to Aw)
    DRY_SPRING(
            // SPRING
            0.01F,  // EARLY_SPRING
            0.00F,  // MID_SPRING
            0.01F,  // LATE_SPRING

            // SUMMER
            0.25F,  // EARLY_SUMMER
            0.93F,  // MID_SUMMER
            1.00F,  // LATE_SUMMER

            // FALL
            1.00F,  // EARLY_FALL
            1.00F,  // MID_FALL
            1.00F,  // LATE_FALL

            // WINTER
            0.87F,  // EARLY_WINTER
            0.35F,  // MID_WINTER
            0.05F   // LATE_WINTER
    ),

    //Semi-arid climate
    SEMI_ARID_WINTER_RAIN(
            // SPRING
            0.3F,
            0.02F,
            0.03F,

            // SUMMER
            0.01F,
            0.00F,
            0.02F,

            // FALL
            0.5F,
            0.10F,
            0.35F,

            // WINTER
            0.40F,
            0.65F,
            0.25F
    ),

    SEMI_ARID_SUMMER_RAIN(
            // SPRING
            0.02F,  // EARLY_SPRING
            0.07F,  // MID_SPRING
            0.15F,  // LATE_SPRING

            // SUMMER
            0.50F,  // EARLY_SUMMER
            0.78F,  // MID_SUMMER
            0.35F,  // LATE_SUMMER

            // FALL
            0.10F,  // EARLY_FALL
            0.05F,  // MID_FALL
            0.02F,  // LATE_FALL

            // WINTER
            0.00F,  // EARLY_WINTER
            0.00F,  // MID_WINTER
            0.00F   // LATE_WINTER
    ),

    //Arid climate.
    ARID(
            // SPRING
            0.01F,
            0.01F,
            0.01F,

            // SUMMER
            0.00F,
            0.00F,
            0.00F,

            // FALL
            0.01F,
            0.01F,
            0.01F,

            // WINTER
            0.15F,
            0.21F,
            0.11F
    );

    private final float earlySpring;
    private final float midSpring;
    private final float lateSpring;

    private final float earlySummer;
    private final float midSummer;
    private final float lateSummer;

    private final float earlyFall;
    private final float midFall;
    private final float lateFall;

    private final float earlyWinter;
    private final float midWinter;
    private final float lateWinter;


    DroughtPattern(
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


    public float getRainChance(SeasonalPhase phase) {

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
}