package com.caiocesarmods.caioclimates.block.SeasonalLeaves;

import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.item.Item;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.IForgeShearable;

import java.util.Random;
import java.util.function.BiPredicate;
import java.util.function.Supplier;

//Oaks drop the acorns when pass to next stage
public class TemperateDeciduousLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> fallStage;
    private final Supplier<Item> fruitItem;
    private final Supplier<Block> leafBurning;
    private final BiPredicate<ServerWorld, BlockPos> winterDamageZone;
    private final SummerHeat minSummerHeat;
    private final SummerHeat maxSummerHeat;
    private final boolean doesDropFruit;


    public TemperateDeciduousLeaves(Properties properties, Supplier<Block> fallStage, Supplier<Item> fruitItem, Supplier<Block> leafBurning,
                                    BiPredicate<ServerWorld, BlockPos> winterDamageZone,
                                    SummerHeat minSummerHeat, SummerHeat maxSummerHeat, boolean doesDropFruit) {
        super(properties);
        this.fallStage = fallStage;
        this.fruitItem = fruitItem;
        this.leafBurning = leafBurning;
        this.winterDamageZone = winterDamageZone;
        this.minSummerHeat = minSummerHeat;
        this.maxSummerHeat = maxSummerHeat;
        this.doesDropFruit = doesDropFruit;
    }

    private boolean doesWinterCauseFrostDamage(ServerWorld world, BlockPos pos) {
        return winterDamageZone.test(world, pos);
    }

    private boolean doesSummerCauseScorching(ServerWorld world, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));

        return maxSummerHeat != null && heat.ordinal() > maxSummerHeat.ordinal();
    }

    private boolean isSummerColdBurning(World world, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));

        return minSummerHeat != null && heat.ordinal() < minSummerHeat.ordinal();

    }

    public boolean ticksRandomly(BlockState state) {
        return true;
    }

    /*
    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        String currentSeason = Season.getSeason(worldIn.getDayTime());
        String currentPhase = SeasonalPhase.getPhase(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        boolean nether = biome.getCategory() == Biome.Category.NETHER;

        if (fallStage != null) {
            //Zone 10
            if (temp > 0.85F && temp < 0.89F) {
                if (("LATE_FALL".equals(currentPhase) && random.nextInt(65) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(25) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);

                    if (doesDropFruit && fruitItem != null) {
                        Item item = fruitItem.get();

                        ItemEntity itemEntity = new ItemEntity(
                                worldIn,
                                pos.getX() + 0.5,
                                pos.getY() + 1,
                                pos.getZ() + 0.5,
                                item.getDefaultInstance()
                        );

                        worldIn.addEntity(itemEntity);
                    }
                }
            }

            //Zone 9
            if (temp > 0.8F && temp < 0.84F) {
                if (("LATE_FALL".equals(currentPhase) && random.nextInt(45) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(15) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);

                    if (doesDropFruit && fruitItem != null) {
                        Item item = fruitItem.get();

                        ItemEntity itemEntity = new ItemEntity(
                                worldIn,
                                pos.getX() + 0.5,
                                pos.getY() + 1,
                                pos.getZ() + 0.5,
                                item.getDefaultInstance()
                        );

                        worldIn.addEntity(itemEntity);
                    }
                }
            }

            //Zone 8
            if (temp > 0.75F && temp < 0.79F) {
                if (("MID_FALL".equals(currentPhase) && random.nextInt(55) == 0)
                        || ("LATE_FALL".equals(currentPhase) && random.nextInt(35) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(5) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);

                    if (doesDropFruit && fruitItem != null) {
                        Item item = fruitItem.get();

                        ItemEntity itemEntity = new ItemEntity(
                                worldIn,
                                pos.getX() + 0.5,
                                pos.getY() + 1,
                                pos.getZ() + 0.5,
                                item.getDefaultInstance()
                        );

                        worldIn.addEntity(itemEntity);
                    }
                }
            }

            //Zone 7-6
            if (temp > 0.65F && temp < 0.74F) {
                if (("EARLY_FALL".equals(currentPhase) && random.nextInt(55) == 0)
                        || ("MID_FALL".equals(currentPhase) && random.nextInt(35) == 0)
                        || ("LATE_FALL".equals(currentPhase) && random.nextInt(15) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(5) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);

                    if (doesDropFruit && fruitItem != null) {
                        Item item = fruitItem.get();

                        ItemEntity itemEntity = new ItemEntity(
                                worldIn,
                                pos.getX() + 0.5,
                                pos.getY() + 1,
                                pos.getZ() + 0.5,
                                item.getDefaultInstance()
                        );

                        worldIn.addEntity(itemEntity);
                    }
                }
            }

            //Zone 6-5
            if (temp > 0.5F && temp < 0.64F) {
                if (("EARLY_FALL".equals(currentPhase) && random.nextInt(35) == 0)
                        || ("MID_FALL".equals(currentPhase) && random.nextInt(25) == 0)
                        || ("LATE_FALL".equals(currentPhase) && random.nextInt(5) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(2) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);

                    if (doesDropFruit && fruitItem != null) {
                        Item item = fruitItem.get();

                        ItemEntity itemEntity = new ItemEntity(
                                worldIn,
                                pos.getX() + 0.5,
                                pos.getY() + 1,
                                pos.getZ() + 0.5,
                                item.getDefaultInstance()
                        );

                        worldIn.addEntity(itemEntity);
                    }
                }
            }

            //Zone 4
            if (temp > 0.4F && temp < 0.49F) {
                if (("EARLY_FALL".equals(currentPhase) && random.nextInt(15) == 0)
                        || ("MID_FALL".equals(currentPhase) && random.nextInt(5) == 0)
                        || (("LATE_FALL".equals(currentPhase) || "WINTER".equals(currentSeason))
                        && random.nextInt(2) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);

                    if (doesDropFruit && fruitItem != null) {
                        Item item = fruitItem.get();

                        ItemEntity itemEntity = new ItemEntity(
                                worldIn,
                                pos.getX() + 0.5,
                                pos.getY() + 1,
                                pos.getZ() + 0.5,
                                item.getDefaultInstance()
                        );

                        worldIn.addEntity(itemEntity);
                    }
                }
            }

            //Zone boreal
            if (temp < 0.39F) {
                if (("FALL".equals(currentSeason) && random.nextInt(5) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(2) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);

                    if (doesDropFruit && fruitItem != null) {
                        Item item = fruitItem.get();

                        ItemEntity itemEntity = new ItemEntity(
                                worldIn,
                                pos.getX() + 0.5,
                                pos.getY() + 1,
                                pos.getZ() + 0.5,
                                item.getDefaultInstance()
                        );

                        worldIn.addEntity(itemEntity);
                    }
                }
            }
        }

        //Leaf kill
        if (leafBurning != null) {
            //frost burn
            if ((("WINTER".equals(currentSeason) && doesWinterCauseFrostDamage(worldIn, pos))
                    || ((isSummerColdBurning(worldIn, pos)))) && random.nextInt(15) == 0) {

                BlockState newState = leafBurning.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
                worldIn.setBlockState(pos, newState, 2);
            }

            //heat burn/scorching
            else if ((nether && (random.nextInt(2) == 0))) {

                BlockState newState = leafBurning.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
                worldIn.setBlockState(pos, newState, 2);
            }

            if ("SUMMER".equals(currentSeason) && doesSummerCauseScorching(worldIn, pos) && (random.nextInt(15) == 0)) {

                BlockState newState = leafBurning.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
                worldIn.setBlockState(pos, newState, 2);
            }
        }
    }*/

    private boolean shouldAdvanceToFall(SeasonalPhase phase,
                                        int zone,
                                        Random random,
                                        boolean useRandomChance) {

        switch (zone) {

            case 10:
                return (phase == SeasonalPhase.LATE_FALL
                        && chance(random, useRandomChance, 65))
                        || (phase.getSeason() == Season.WINTER
                        && chance(random, useRandomChance, 25));

            case 9:
                return (phase == SeasonalPhase.LATE_FALL
                        && chance(random, useRandomChance, 45))
                        || (phase.getSeason() == Season.WINTER
                        && chance(random, useRandomChance, 15));

            case 8:
                return (phase == SeasonalPhase.MID_FALL
                        && chance(random, useRandomChance, 55))
                        || (phase == SeasonalPhase.LATE_FALL
                        && chance(random, useRandomChance, 35))
                        || (phase.getSeason() == Season.WINTER
                        && chance(random, useRandomChance, 5));

            case 7:
            case 6:
                return (phase == SeasonalPhase.EARLY_FALL
                        && chance(random, useRandomChance, 55))
                        || (phase == SeasonalPhase.MID_FALL
                        && chance(random, useRandomChance, 35))
                        || (phase == SeasonalPhase.LATE_FALL
                        && chance(random, useRandomChance, 15))
                        || (phase.getSeason() == Season.WINTER
                        && chance(random, useRandomChance, 5));

            case 5:
                return (phase == SeasonalPhase.EARLY_FALL
                        && chance(random, useRandomChance, 35))
                        || (phase == SeasonalPhase.MID_FALL
                        && chance(random, useRandomChance, 25))
                        || (phase == SeasonalPhase.LATE_FALL
                        && chance(random, useRandomChance, 5))
                        || (phase.getSeason() == Season.WINTER
                        && chance(random, useRandomChance, 2));

            case 4:
                return (phase == SeasonalPhase.EARLY_FALL
                        && chance(random, useRandomChance, 15))
                        || (phase == SeasonalPhase.MID_FALL
                        && chance(random, useRandomChance, 5))
                        || ((phase == SeasonalPhase.LATE_FALL
                        || phase.getSeason() == Season.WINTER)
                        && chance(random, useRandomChance, 2));

                //Boreal
            default:
                return (phase.getSeason() == Season.FALL
                        && chance(random, useRandomChance, 5))
                        || (phase.getSeason() == Season.WINTER
                        && chance(random, useRandomChance, 2));
        }
    }

    private boolean chance(Random random,
                           boolean useRandomChance,
                           int odds) {

        return !useRandomChance || random.nextInt(odds) == 0;

    }

    private void advanceToFall(BlockState state,
                               ServerWorld world,
                               BlockPos pos) {

        BlockState newState = fallStage.get().getDefaultState()
                .with(DISTANCE, state.get(DISTANCE))
                .with(PERSISTENT, state.get(PERSISTENT));

        world.setBlockState(pos, newState, 2);

        dropFruit(world, pos);

    }

    private void dropFruit(ServerWorld world,
                           BlockPos pos) {

        if (!doesDropFruit || fruitItem == null)
            return;

        ItemEntity entity = new ItemEntity(
                world,
                pos.getX() + 0.5,
                pos.getY() + 1,
                pos.getZ() + 0.5,
                fruitItem.get().getDefaultInstance());

        world.addEntity(entity);

    }

    private boolean isSummerStageOutdated(ServerWorld worldIn, int zone) {
        SeasonalPhase phase = SeasonalPhase.getPhase(worldIn.getDayTime());

        switch (zone) {
            case 10:
            case 9:
                return phase.ordinal() >= SeasonalPhase.EARLY_WINTER.ordinal();
            case 8:
                return phase.ordinal() >= SeasonalPhase.LATE_FALL.ordinal();
            case 7:
            case 6:
            case 5:
                return phase.ordinal() >= SeasonalPhase.MID_FALL.ordinal();
            default:
                return phase.ordinal() >= SeasonalPhase.EARLY_FALL.ordinal();
        }
    }

    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {

        SeasonalPhase phase = SeasonalPhase.getPhase(worldIn.getDayTime());

        int zone = HardinessZones.getZone(worldIn, pos);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        Biome biome = worldIn.getBiome(pos);
        boolean nether = biome.getCategory() == Biome.Category.NETHER;

        if (isSummerStageOutdated(worldIn, zone)) {
            advanceToFall(state, worldIn, pos);
            return;
        }

        else if (shouldAdvanceToFall(phase, zone, random, true)) {
            advanceToFall(state, worldIn, pos);
            return;
        }

        //Leaf kill
        if (leafBurning != null) {
            Season currentSeason = Season.getSeason(worldIn.getDayTime());

            //frost burn
            if (((currentSeason == Season.WINTER && doesWinterCauseFrostDamage(worldIn, pos))
                    || ((isSummerColdBurning(worldIn, pos)))) && random.nextInt(15) == 0) {

                BlockState newState = leafBurning.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
                worldIn.setBlockState(pos, newState, 2);
            }

            //heat burn/scorching
            else if ((nether && (random.nextInt(2) == 0))) {

                BlockState newState = leafBurning.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
                worldIn.setBlockState(pos, newState, 2);
            }

            if (currentSeason == Season.SUMMER && doesSummerCauseScorching(worldIn, pos) && (random.nextInt(15) == 0)) {

                BlockState newState = leafBurning.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
                worldIn.setBlockState(pos, newState, 2);
            }
        }
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }
}
