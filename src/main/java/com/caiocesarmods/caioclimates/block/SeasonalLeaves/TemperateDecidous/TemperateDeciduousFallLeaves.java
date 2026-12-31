package com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateDecidous;

import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Climate.Seasons.ISeasonalLeaves;
import com.caiocesarmods.caioclimates.Climate.Seasons.SeasonTransitionManager;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Climate.Seasons.Season;
import com.caiocesarmods.caioclimates.Climate.Seasons.SeasonalPhase;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.util.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.IForgeShearable;

import java.util.Random;
import java.util.function.BiPredicate;
import java.util.function.Supplier;

//Oaks drop the acorns when pass to next stage
public class TemperateDeciduousFallLeaves extends LeavesBlock implements IForgeShearable, ISeasonalLeaves {
    private final Supplier<Block> summerStage;
    private final Supplier<Block> dormantStage;
    private final Supplier<Block> fruitlessStage;
    private final Supplier<Item> fruitItem;
    private final Supplier<Block> branchKill;
    private final Supplier<Block> branchBurn;
    private final BiPredicate<ServerWorld, BlockPos> winterDamageZone;
    private final SummerHeat minSummerHeat;
    private final SummerHeat maxSummerHeat;
    private final boolean isFruitBearing;
    private final boolean doesDropFruit;

    public TemperateDeciduousFallLeaves(Properties properties,
                                        Supplier<Block> summerStage, Supplier<Block> dormantStage,
                                        Supplier<Block> fruitlessStage,
                                        Supplier<Item> fruitItem,
                                        Supplier<Block> branchKill, Supplier<Block> branchBurn,
                                        BiPredicate<ServerWorld, BlockPos> winterDamageZone,
                                        SummerHeat minSummerHeat, SummerHeat maxSummerHeat,
                                        boolean isFruitBearing, boolean doesDropFruit) {
        super(properties);
        this.summerStage = summerStage;
        this.dormantStage = dormantStage;
        this.fruitlessStage = fruitlessStage;
        this.fruitItem = fruitItem;
        this.branchKill = branchKill;
        this.branchBurn = branchBurn;
        this.winterDamageZone = winterDamageZone;
        this.minSummerHeat = minSummerHeat;
        this.maxSummerHeat = maxSummerHeat;
        this.isFruitBearing = isFruitBearing;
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

    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        String currentSeason = String.valueOf(Season.getSeason(worldIn.getDayTime()));
        String currentPhase = String.valueOf(SeasonalPhase.getPhase(worldIn.getDayTime()));

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        boolean nether = biome.getCategory() == Biome.Category.NETHER;

        //In season fruit drop
        /*
        if (fruitlessStage != null && fruitItem != null && isFruitBearing && doesDropFruit && random.nextInt(100) == 0) {

            BlockState newState = fruitlessStage.get().getDefaultState()
                    .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);
        }*/

        if (dormantStage != null) {
            //Zone 9 to 10
            if (temp > 0.8F && temp < 0.89F) {
                if (("WINTER".equals(currentSeason) && random.nextInt(15) == 0)
                        || (!"FALL".equals(currentSeason) && !"WINTER".equals(currentSeason) && random.nextInt(2) == 0)) {

                    BlockState newState = dormantStage.get().getDefaultState()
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

            //Zone 7 to 8
            if (temp > 0.7F && temp < 0.79F) {
                if (("WINTER".equals(currentSeason) && random.nextInt(10) == 0)
                        || (!"FALL".equals(currentSeason) && !"WINTER".equals(currentSeason) && random.nextInt(2) == 0)) {

                    BlockState newState = dormantStage.get().getDefaultState()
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

            //Zone 6
            if (temp > 0.6F && temp < 0.69F) {
                if (("LATE_FALL".equals(currentSeason) && random.nextInt(75) ==0) ||
                        ("WINTER".equals(currentSeason) && random.nextInt(10) == 0)
                        || (!"FALL".equals(currentSeason) && !"WINTER".equals(currentSeason) && random.nextInt(2) == 0)) {

                    BlockState newState = dormantStage.get().getDefaultState()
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

            //Zone 5 - 4
            if (temp > 0.4F && temp < 0.59F) {
                if (("MID_FALL".equals(currentSeason) && random.nextInt(75) ==0) ||
                        ("LATE_FALL".equals(currentSeason) && random.nextInt(35) ==0) ||
                        (!"FALL".equals(currentSeason) && random.nextInt(2) == 0)) {

                    BlockState newState = dormantStage.get().getDefaultState()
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

            //Boreal
            if (temp > 0.39F) {
                if (("EARLY_FALL".equals(currentPhase) && random.nextInt(75) == 0)
                        || ("MID_FALL".equals(currentPhase) && random.nextInt() == 25)
                        || ("LATE_FALL".equals(currentPhase) && random.nextInt() == 10)
                        || (!"FALL".equals(currentSeason) && random.nextInt(2) == 0)) {

                    BlockState newState = dormantStage.get().getDefaultState()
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

        if (branchKill != null) {
            //frost burn
            if ((("WINTER".equals(currentSeason) && doesWinterCauseFrostDamage(worldIn, pos))
                    || ((isSummerColdBurning(worldIn, pos)))) && random.nextInt(15) == 0) {

                BlockState newState = branchKill.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
                worldIn.setBlockState(pos, newState, 2);
            }

            //heat burn/scorching
            if ("SUMMER".equals(currentSeason) && doesSummerCauseScorching(worldIn, pos) && (random.nextInt(15) == 0)) {

                BlockState newState = branchKill.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
                worldIn.setBlockState(pos, newState, 2);
            }
        }

        if (branchBurn != null && nether && random.nextInt(2) == 0) {
            BlockState newState = branchBurn.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
            worldIn.setBlockState(pos, newState, 2);

        }
    }

    @Override
    public ActionResultType onBlockActivated(BlockState state, World worldIn, BlockPos pos, PlayerEntity player, Hand handIn, BlockRayTraceResult hit) {
        if (!worldIn.isRemote && isFruitBearing && fruitlessStage != null && fruitItem != null) {

            int distance = state.get(LeavesBlock.DISTANCE);
            boolean persistent = state.get(LeavesBlock.PERSISTENT);

            Item item = fruitItem.get();
            ItemEntity itemEntity = new ItemEntity(worldIn, pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, item.getDefaultInstance());

            worldIn.addEntity(itemEntity);

            BlockState newState = fruitlessStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
            worldIn.setBlockState(pos, newState, 2);

            worldIn.playSound(null, pos, SoundEvents.BLOCK_GRASS_BREAK, SoundCategory.BLOCKS, 1.0F, 1.0F);

        }
        return ActionResultType.SUCCESS;
    }

    @Override
    public void synchronizeSeason(BlockState state, ServerWorld world, BlockPos pos, SeasonalPhase phase) {

        int zone = HardinessZones.getZone(world, pos);

        boolean fallOutdated = SeasonTransitionManager.isFallStageOutdated(phase, zone);
        boolean winterOutdated = SeasonTransitionManager.isWinterStageOutdated(phase, zone);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        if (fallOutdated && dormantStage != null) {

            BlockState newState = dormantStage.get().getDefaultState()
                    .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
            world.setBlockState(pos, newState, 2);

            return;
        }

        if (winterOutdated && summerStage != null) {

            BlockState newState = summerStage.get().getDefaultState()
                    .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
            world.setBlockState(pos, newState, 2);

            return;
        }
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }


}
