package com.caiocesarmods.caioclimates.Climate.HardinessZones;

import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPatternRegistry;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class TreeClimateConditions {
    private static final Map<ResourceLocation, SaplingHardiness> RANGES = new HashMap<>();

    public static void register(ResourceLocation sapling,
                                int minZone, int maxZone, int minSaplingWinterHardiness, int leafColdHardiness,
                                float minDownfall, float maxDownfall,
                                SummerHeat minSummerHeat, SummerHeat maxSummerHeat, SummerHeat maxSaplingSummerHardiness, SummerHeat leafScorchingTemperature,
                                Biome.RainType restrictedRainType,
                                boolean canGrowUnderGlass, boolean needsCanopySheltering,
                                DroughtPattern... restrictedDroughtPatterns) {

        RANGES.put(sapling, new SaplingHardiness(
                minZone, maxZone, minSaplingWinterHardiness, leafColdHardiness,
                minDownfall, maxDownfall,
                minSummerHeat, maxSummerHeat, maxSaplingSummerHardiness, leafScorchingTemperature,
                restrictedRainType, canGrowUnderGlass, needsCanopySheltering, restrictedDroughtPatterns));

        //If the species can grow in Phoenix, AZ, its leaf scorching is unbearable.
        /// Vanilla Minecraft
        TreeClimateConditions.register(new ResourceLocation("minecraft", "oak_sapling"),
                3, 10, 5, 3,
                0F, 1F,
                SummerHeat.MILD, SummerHeat.VERY_HOT, SummerHeat.HOT, SummerHeat.SCORCHING,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("minecraft", "spruce_sapling"),
                1, 7, 2, 1,
                0F, 1F,
                SummerHeat.TUNDRA_COLD, SummerHeat.HOT, SummerHeat.HOT, SummerHeat.VERY_HOT,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("minecraft", "birch_sapling"),
                2, 7, 3, 2,
                0F, 1F,
                SummerHeat.COOLER, SummerHeat.WARM, SummerHeat.WARM, SummerHeat.HOT,
                Biome.RainType.NONE, false, false);

        TreeClimateConditions.register(new ResourceLocation("minecraft", "jungle_sapling"), //Max zone 11 because of cacao
                11, 12, 11,10,
                0F, 1F,
                SummerHeat.WARM, SummerHeat.VERY_HOT, SummerHeat.HOT, SummerHeat.SCORCHING,
            null, false, false,
                DroughtPattern.SEMI_ARID_WINTER_RAIN, DroughtPattern.SEMI_ARID_SUMMER_RAIN, DroughtPattern.ARID);

        TreeClimateConditions.register(new ResourceLocation("minecraft", "acacia_sapling"),
                9, 12, 10, 9,
                0F, 1F,
                SummerHeat.MILD, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
                Biome.RainType.RAIN, false, false);

        TreeClimateConditions.register(new ResourceLocation("minecraft", "dark_oak_sapling"),
                3, 9, 5, 3,
                0F, 1F,
                SummerHeat.MILD, SummerHeat.VERY_HOT, SummerHeat.HOT, SummerHeat.SCORCHING,
                Biome.RainType.NONE, false, false);

        TreeClimateConditions.register(new ResourceLocation("minecraft", "bamboo_sapling"),
                4, 12, 7, 4,
                0F, 1F,
                SummerHeat.MILD, SummerHeat.VERY_HOT, SummerHeat.VERY_HOT, SummerHeat.SCORCHING,
            null, false, true);

        TreeClimateConditions.register(new ResourceLocation("minecraft", "bamboo_tree_sapling"),
                4, 12, 7, 4,
                0F, 1F,
                SummerHeat.MILD, SummerHeat.VERY_HOT, SummerHeat.VERY_HOT, SummerHeat.SCORCHING,
                null, false, true);

        //Use another register method, not aimed to trees;
        //PlantClimateConditions.register(new ResourceLocation("minecraft", "sweet_berry_bush"), 0, 6, 0, 0, 0F, 1F, SummerHeat.ICY, SummerHeat.MILD, SummerHeat.MILD, null, false, false);

    /// Caio Cesar's Biomes saplings
        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "acerola_sapling"),
                9, 12, 10, 9,
                0F, 1F,
                SummerHeat.HOT, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "agathis_sapling"),
                9, 12, 10, 8,
                0F, 1F,
                SummerHeat.MILD, SummerHeat.VERY_HOT, SummerHeat.HOT, SummerHeat.SCORCHING,
                Biome.RainType.NONE, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "aleppo_pine_sapling"),
                8, 10, 9, 8,
                0F, 1F,
                SummerHeat.HOT, SummerHeat.SCORCHING, SummerHeat.SCORCHING, SummerHeat.UNBEARABLE,
                Biome.RainType.RAIN, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "almond_sapling"),
                5, 10, 8, 5,
                0F, 1F,
                SummerHeat.WARM, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
                Biome.RainType.RAIN, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "apple_sapling"),
                2, 10, 7, 2,
                0F, 1F,
                SummerHeat.COOLER, SummerHeat.VERY_HOT, SummerHeat.HOT, SummerHeat.SCORCHING,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "aspen_sapling"),
                2, 7, 3, 1,
                0F, 1F,
                SummerHeat.COOLER, SummerHeat.WARM, SummerHeat.WARM, SummerHeat.HOT,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "avocado_sapling"),
                8, 12, 10, 8,
                0F, 1F,
                SummerHeat.MILD, SummerHeat.VERY_HOT, SummerHeat.HOT, SummerHeat.SCORCHING,
            null, false, false,
                DroughtPattern.SEMI_ARID_WINTER_RAIN, DroughtPattern.SEMI_ARID_SUMMER_RAIN, DroughtPattern.ARID);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "bald_cypress_sapling"),
                4, 11, 5, 4,
                0F, 1F,
                SummerHeat.MILD, SummerHeat.VERY_HOT, SummerHeat.VERY_HOT, SummerHeat.SCORCHING,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "banana_sapling"),
                9, 12, 10, 9,
                0F, 1F,
                SummerHeat.MILD, SummerHeat.VERY_HOT, SummerHeat.VERY_HOT, SummerHeat.SCORCHING,
                Biome.RainType.NONE, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "baobab_sapling"),
                10, 12, 11, 10,
                0F, 1F,
                SummerHeat.HOT, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
                Biome.RainType.RAIN, false, false); //Leaf hardiness is 10 because it must suffer leaf damage when zone 10 gets too close to 9 (10a, equivalent, limiting it to the warmest sites in zone 10, equivalent to 10b)


        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "blue_spruce_sapling"),
                2, 7, 3, 2,
                0.0F, 0.6F,
                SummerHeat.TUNDRA_COLD, SummerHeat.WARM, SummerHeat.WARM, SummerHeat.HOT,
                null, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "bunya_pine_sapling"),
                9, 11, 10, 8,
                0.0F, 1.0F,
                SummerHeat.COOLER, SummerHeat.VERY_HOT, SummerHeat.HOT, SummerHeat.SCORCHING,
                null, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "european_beech_sapling"),
                4, 8, 8, 4,
                0.4F, 1F,
                SummerHeat.COOLER, SummerHeat.WARM, SummerHeat.WARM, SummerHeat.HOT,
                null, false, false,
                DroughtPattern.SEMI_ARID_WINTER_RAIN, DroughtPattern.SEMI_ARID_SUMMER_RAIN, DroughtPattern.ARID);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "silver_bismarck_palm_sapling"),
                9, 12, 10, 9,
                0F, 1F,
                SummerHeat.MILD, SummerHeat.SCORCHING, SummerHeat.SCORCHING, SummerHeat.UNBEARABLE,
                null, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "black_poplar_sapling"),
                2, 10, 2, 4,
                0F, 1F,
                SummerHeat.COOLER, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
                null, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "blackwood_acacia_sapling"),
                8, 10, 9, 8,
                0F, 1F,
                SummerHeat.MILD, SummerHeat.SCORCHING, SummerHeat.HOT, SummerHeat.UNBEARABLE,
            null, false, false,
                DroughtPattern.SEMI_ARID_WINTER_RAIN, DroughtPattern.SEMI_ARID_SUMMER_RAIN, DroughtPattern.ARID);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "canary_date_sapling"),
                9, 12, 9, 8,
                0.0F, 1F,
                SummerHeat.HOT, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
                Biome.RainType.NONE, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "cinnamon_sapling"),
                10, 12, 11, 10,
                0.8F, 1F,
                SummerHeat.HOT, SummerHeat.VERY_HOT, SummerHeat.HOT, SummerHeat.SCORCHING,
                Biome.RainType.NONE, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "crape_myrtle_red_sapling"),
                5, 12, 7, 5,
                0.0F, 1F,
                SummerHeat.MILD, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "crape_myrtle_purple_sapling"),
                5, 12, 7, 5,
                0.0F, 1F,
                SummerHeat.MILD, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "crape_myrtle_white_sapling"),
                5, 12, 7, 5,
                0.0F, 1F,
                SummerHeat.MILD, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "crape_myrtle_pink_sapling"),
                5, 12, 7, 5,
                0.0F, 1F,
                SummerHeat.MILD, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "pohutukawa_sapling"),
                9, 12, 10, 8,
                0.0F, 1F,
                SummerHeat.MILD, SummerHeat.VERY_HOT, SummerHeat.HOT, SummerHeat.SCORCHING,
            null, false, false, DroughtPattern.ARID);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "durian_sapling"),
                11, 12, 11, 11,
                0.7F, 1F,
                SummerHeat.HOT, SummerHeat.VERY_HOT, SummerHeat.HOT, SummerHeat.SCORCHING,
                Biome.RainType.NONE, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "lychee_sapling"),
                9, 12, 10, 9,
                0.35F, 1F,
                SummerHeat.WARM, SummerHeat.VERY_HOT, SummerHeat.HOT, SummerHeat.SCORCHING,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "mango_sapling"),
                10, 12, 11, 10,
                0.0F, 1F,
                SummerHeat.WARM, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
                null, false, false); //Can only grow in desert with watering/near rivers or oasis

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "monkey_puzzle_sapling"),
                7, 10, 9, 6,
                0.7F, 1F,
                SummerHeat.COOLER, SummerHeat.WARM, SummerHeat.WARM, SummerHeat.VERY_HOT,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("caiocesarbiomes", "fig_sapling"),
                5, 10, 8, 5,
                0F, 1F,
                SummerHeat.MILD, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
            null, false, false);

    //Soursop, Mangosteen, Rambutan are ultratropical (zone 11 to above)

    ///Brazillian Biomes
        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "acai_sapling"),
                11, 12, 11, 11,
                0.5F, 1F,
                SummerHeat.HOT, SummerHeat.VERY_HOT, SummerHeat.HOT, SummerHeat.SCORCHING,
                Biome.RainType.NONE, false, false);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "acoita_cavalo_sapling"),
                9, 12, 10, 9,
                0F, 1F,
                SummerHeat.MILD, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
            null, false, false,
                DroughtPattern.ARID);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "algarrobillo_sapling"),
                9, 12, 10, 9,
                0F, 0.7F,
                SummerHeat.MILD, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "apricot_ipe_sapling"),
                9, 12, 10, 9,
                0F, 1F,
                SummerHeat.MILD, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "babassu_sapling"),
                11, 12, 11, 11,
                0F, 1F,
                SummerHeat.HOT, SummerHeat.VERY_HOT, SummerHeat.VERY_HOT, SummerHeat.SCORCHING,
            null, false, false,
                DroughtPattern.SEMI_ARID_WINTER_RAIN, DroughtPattern.SEMI_ARID_SUMMER_RAIN, DroughtPattern.ARID);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "bacuri_sapling"),
                11, 12, 11, 11,
                0F, 1F,
                SummerHeat.HOT, SummerHeat.VERY_HOT, SummerHeat.VERY_HOT, SummerHeat.SCORCHING,
            null, false, false,
                DroughtPattern.SEMI_ARID_WINTER_RAIN, DroughtPattern.SEMI_ARID_SUMMER_RAIN, DroughtPattern.ARID);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "balsa_sapling"),
                11, 12, 11, 11,
                0F, 1F,
                SummerHeat.HOT, SummerHeat.VERY_HOT, SummerHeat.VERY_HOT, SummerHeat.SCORCHING,
            null, false, false,
                DroughtPattern.SEMI_ARID_WINTER_RAIN, DroughtPattern.SEMI_ARID_SUMMER_RAIN, DroughtPattern.ARID);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "black_jurema_sapling"),
                9, 12, 10, 9,
                0.0F, 0.6F,
                SummerHeat.MILD, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "black_sucupira_sapling"),
                10, 12, 11, 10,
                0.0F, 1.0F,
                SummerHeat.WARM, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "bracatinga_sapling"),
                8, 10, 9, 8,
                0.7F, 1F,
                SummerHeat.MILD, SummerHeat.HOT, SummerHeat.HOT, SummerHeat.VERY_HOT,
                Biome.RainType.NONE, false, false);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "brazillian_pepper_sapling"),
                9, 12, 10, 9,
                0.0F, 1F,
                SummerHeat.MILD, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
            null, false, false);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "cambuci_sapling"),
                9, 11, 10, 9,
                0.8F, 1F,
                SummerHeat.MILD, SummerHeat.HOT, SummerHeat.HOT, SummerHeat.VERY_HOT,
                Biome.RainType.NONE, false, false);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "jenipapo_sapling"),
                10, 12, 11, 10,
                0F, 1F,
                SummerHeat.WARM, SummerHeat.VERY_HOT, SummerHeat.VERY_HOT, SummerHeat.SCORCHING,
            null, false, false,
                DroughtPattern.ARID);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "parana_pine_sapling"),
                9, 10, 10, 8,
                0F, 1F,
                SummerHeat.MILD, SummerHeat.HOT, SummerHeat.WARM, SummerHeat.VERY_HOT,
            null, false, false,
                DroughtPattern.SEMI_ARID_WINTER_RAIN, DroughtPattern.SEMI_ARID_SUMMER_RAIN, DroughtPattern.ARID);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "kapok_sapling"),
                10, 12, 11, 10,
                7F, 1F,
                SummerHeat.HOT, SummerHeat.VERY_HOT, SummerHeat.VERY_HOT, SummerHeat.SCORCHING,
            null, false, false,
                DroughtPattern.SEMI_ARID_WINTER_RAIN, DroughtPattern.SEMI_ARID_SUMMER_RAIN, DroughtPattern.ARID);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "sapucaia_sapling"),
                10, 12, 11, 10,
                0F, 1F,
                SummerHeat.WARM, SummerHeat.VERY_HOT, SummerHeat.WARM, SummerHeat.SCORCHING,
            null, false, false,
                DroughtPattern.SEMI_ARID_WINTER_RAIN, DroughtPattern.SEMI_ARID_SUMMER_RAIN, DroughtPattern.ARID);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "yellow_ipe_sapling"),
                9, 12, 10, 9,
                0.0F, 1F,
                SummerHeat.MILD, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
            null, false, false);

        /*
        PlantClimateConditions.register(new ResourceLocation("brbiomesmod", "yellow_highland_ipe_sapling"),
                8, 12, 10, 9,
                0.0F, 1F,
                SummerHeat.MILD, SummerHeat.HOT, SummerHeat.MILD, SummerHeat.VERY_HOT,
                null, false, false);*/

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "yellow_mombin_sapling"),
                10, 12, 11, 10,
                0F, 1F,
                SummerHeat.HOT, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
            null, false, false, DroughtPattern.ARID);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "yerba_mate_sapling"),
                9, 10, 10, 8,
                0F, 1F,
                SummerHeat.HOT, SummerHeat.SCORCHING, SummerHeat.VERY_HOT, SummerHeat.UNBEARABLE,
                null, true, true,
                DroughtPattern.ARID, DroughtPattern.SEMI_ARID_WINTER_RAIN, DroughtPattern.SEMI_ARID_SUMMER_RAIN);

        TreeClimateConditions.register(new ResourceLocation("brbiomesmod", "imbuia_sapling"),
                9, 10, 10, 8,
                0.76F, 1F,
                SummerHeat.MILD, SummerHeat.WARM, SummerHeat.WARM, SummerHeat.HOT,
                Biome.RainType.NONE,
                false, true);

    }

    public static int getMinWinterHardinessForPlant(ResourceLocation sapling) {
        SaplingHardiness range = RANGES.get(sapling);
        return range != null ? range.getMinZone() : -1;
    }

    public static int getMaxWinterHardinessForPlant(ResourceLocation sapling) {
        SaplingHardiness range = RANGES.get(sapling);
        return range != null ? range.getMaxZone() : -1;
    }

    public static int getMinWinterHardinessForSapling(ResourceLocation sapling) {
        SaplingHardiness range = RANGES.get(sapling);
        return range != null ? range.getMinSaplingWinterHardiness() : -1;
    }

    public static float getMinDownfallForPlant(ResourceLocation sapling) {
        SaplingHardiness range = RANGES.get(sapling);
        return range != null ? range.getMinDownfall() : -1;
    }

    public static float getMaxDownfallForPlant(ResourceLocation sapling) {
        SaplingHardiness range = RANGES.get(sapling);
        return range != null ? range.getMaxDownfall() : -1;
    }

    public static SummerHeat getMinSummerHeatForPlant(ResourceLocation sapling) {
        SaplingHardiness range = RANGES.get(sapling);
        return range.getMinSummerHeat();
    }

    public static SummerHeat getMaxSummerHeatForPlant(ResourceLocation sapling) {
        SaplingHardiness range = RANGES.get(sapling);
        return range.getMaxSummerHeat();
    }

    public static SummerHeat getMaxSummerHeatForSapling(ResourceLocation sapling) {
        SaplingHardiness range = RANGES.get(sapling);
        return range.getMaxSaplingSummerHardiness();
    }

    public static Biome.RainType getWrongRainTypeForPlant(ResourceLocation sapling) {
        SaplingHardiness range = RANGES.get(sapling);
        return range.getRestrictedRainType();
    }

    public static Set<DroughtPattern> getRestrictedDroughtPatternForPlant(ResourceLocation sapling) {
        SaplingHardiness range = RANGES.get(sapling);
        return range.getRestrictedDroughtPatterns();
    }

    public static boolean isRegistered(ResourceLocation sapling) {
        return RANGES.containsKey(sapling);
    }

    public static boolean doesSaplingNeedCanopySheltering(ResourceLocation sapling, World world, BlockPos pos) {
        SaplingHardiness range = RANGES.get(sapling);

        if (range == null) {
            return false;
        }

        else if (!range.needsCanopySheltering()) {
            return false;
        }

        return true;
    }

    public static boolean isSuitable(ResourceLocation sapling, World world, BlockPos pos) {
        SaplingHardiness range = RANGES.get(sapling);

        if (range == null) {
            return true;
        }

        ///Hardiness zone
        int zone = HardinessZones.getZone(world, pos);

        if (!range.isSuitable(zone)) {
            return false;
        }

        ///Summer heat
        Biome biome = world.getBiome(pos);

        SummerHeat summerHeat =
                SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));

        if (!range.isSuitableSummerHeat(summerHeat)) {return false;}

        ///RainType
        Biome.RainType rainType = biome.getPrecipitation();
        if (range.getRestrictedRainType() != null
                && rainType == range.getRestrictedRainType()) {
            return false;
        }

        DroughtPattern restrictedDroughtPatterns = DroughtPatternRegistry.get(biome);
        Set<DroughtPattern> restrictedPatterns = range.getRestrictedDroughtPatterns();

        if (restrictedDroughtPatterns != null
                && restrictedPatterns.contains(restrictedDroughtPatterns)) {
            return false;
        }

        /// Downfall
        float suitableDownfall = biome.getDownfall();

        if (!range.isDownfallSuitable(suitableDownfall)) {
            return false;
        }

        return true;
    }

    public static boolean isProtectedByLeaves(ServerWorld world, BlockPos pos) {

        BlockPos.Mutable mutable = new BlockPos.Mutable();

        for (int y = pos.getY() + 1; y < world.getHeight(); y++) {
            mutable.setPos(pos.getX(), y, pos.getZ());
            BlockState state = world.getBlockState(mutable);

            if (state.getBlock() instanceof LeavesBlock) {
                return true; // Found canopy → protected
            }

            if (world.canSeeSky(mutable)) {
                return false; // Open sky → not protected
            }
        }

        return false;
    }

    public static String getUnsuitableMessage(ResourceLocation sapling, World world, BlockPos pos) {
        SaplingHardiness range = RANGES.get(sapling);

        if (range == null) {
            return null;
        }

        Biome biome = world.getBiome(pos);

        /// Hardiness zone
        int zone = HardinessZones.getZone(world, pos);

        if (zone < range.getMinZone()) {
            return "The winters here are too cold for this sapling.";
        }

        if (zone > range.getMaxZone()) {
            return "The winters here are too hot for this sapling.";
        }

        /// Summer heat
        SummerHeat summerHeat = SummerHeat.fromTemperature(
                SummerHeatHelper.get(world, pos));

       if (range.getMinSummerHeat() != null
                && summerHeat.ordinal() < range.getMinSummerHeat().ordinal()) {
            return "The summers here are too cold for this sapling.";
        }

        if (range.getMaxSummerHeat() != null
                && summerHeat.ordinal() > range.getMaxSummerHeat().ordinal()) {
            return "The summers here are too hot for this sapling.";
        }

        /// RainType
        Biome.RainType rainType = biome.getPrecipitation();

        DroughtPattern restrictedDroughtPatterns = DroughtPatternRegistry.get(biome);
        Set<DroughtPattern> restrictedPatterns = range.getRestrictedDroughtPatterns();

        if (range.getRestrictedRainType() == rainType) {

            if (rainType == Biome.RainType.NONE) {
                return "This biome is too dry for this sapling.";
            }

            if (rainType == Biome.RainType.RAIN) {
                return "This biome is too wet for this sapling.";
            }

        }

        if (restrictedDroughtPatterns != null && restrictedPatterns != null
                && restrictedPatterns.contains(restrictedDroughtPatterns)) {
            return "This biome is too dry for this sapling.";
        }

        /// Downfall
        float biomeDownfall = biome.getDownfall();

        if (biomeDownfall > range.getMaxDownfall()) {
            return "This biome is too wet for this sapling.";
        }

        if (biomeDownfall < range.getMinDownfall()) {
            return "This biome is too dry for this sapling.";
        }

        ///Canopy sheltering
        if (doesSaplingNeedCanopySheltering(sapling, world, pos) && !isProtectedByLeaves((ServerWorld) world, pos)) {
            return "This sapling needs shadow under a canopy to thrive.";
        }

        return null;
    }
}

