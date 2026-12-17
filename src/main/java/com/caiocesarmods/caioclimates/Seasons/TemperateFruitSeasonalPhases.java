package com.caiocesarmods.caioclimates.Seasons;

import java.util.Collections;
import java.util.EnumSet;

//Blacklist (do not apply): mulberry, pink peppers, olive
//Harvest Season non-list (don't drop the fruit in harvest season): persimmon, rowan, pomegranate, hawthorn
public enum TemperateFruitSeasonalPhases {
    //Caio Cesar's Naturalistic Voyage
    APPLE_TEMPERATE(SeasonalPhase.EARLY_SUMMER, SeasonalPhase.MID_SUMMER, SeasonalPhase.LATE_SUMMER),
    APPLE_SUBTROPICAL(SeasonalPhase.LATE_SPRING, SeasonalPhase.EARLY_SUMMER, SeasonalPhase.MID_SUMMER,
            SeasonalPhase.LATE_SUMMER, SeasonalPhase.EARLY_FALL),
    PEACH(SeasonalPhase.EARLY_SUMMER, SeasonalPhase.MID_SUMMER, SeasonalPhase.LATE_SUMMER);
    //Brazilian Biomes

    private final EnumSet<SeasonalPhase> phases;

    TemperateFruitSeasonalPhases(SeasonalPhase... phases) {
        this.phases = EnumSet.noneOf(SeasonalPhase.class);
        Collections.addAll(this.phases, phases);
    }

    public boolean contains(SeasonalPhase phase) {
        return phases.contains(phase);
    }
}
