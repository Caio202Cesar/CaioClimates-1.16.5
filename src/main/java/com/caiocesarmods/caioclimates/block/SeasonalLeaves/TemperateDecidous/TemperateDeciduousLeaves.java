package com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateDecidous;

import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Climate.Seasons.SeasonTransitionManager;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Climate.Seasons.ISeasonalLeaves;
import com.caiocesarmods.caioclimates.Climate.Seasons.Season;
import com.caiocesarmods.caioclimates.Climate.Seasons.SeasonalPhase;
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

import static com.caiocesarmods.caioclimates.Climate.Seasons.SeasonTransitionManager.shouldAdvanceToFall;

public class TemperateDeciduousLeaves extends LeavesBlock implements IForgeShearable, ISeasonalLeaves {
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

    private void advanceToFall(BlockState state, ServerWorld world, BlockPos pos) {

        BlockState newState = fallStage.get().getDefaultState()
                .with(DISTANCE, state.get(DISTANCE)).with(PERSISTENT, state.get(PERSISTENT));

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

    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {

        SeasonalPhase phase = SeasonalPhase.getPhase(worldIn.getDayTime());

        int zone = HardinessZones.getZone(worldIn, pos);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        Biome biome = worldIn.getBiome(pos);
        boolean nether = biome.getCategory() == Biome.Category.NETHER;

        if (shouldAdvanceToFall(phase, zone, random, true)) {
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

    @Override
    public void synchronizeSeason(BlockState state, ServerWorld world, BlockPos pos, SeasonalPhase phase) {

        int zone = HardinessZones.getZone(world, pos);

        Block currentBlock = state.getBlock();

        boolean summerOutdated =
                SeasonTransitionManager.isSummerStageOutdated(phase, zone);

        boolean fallOutdated =
                SeasonTransitionManager.isFallStageOutdated(phase, zone);

        boolean winterOutdated =
                SeasonTransitionManager.isWinterStageOutdated(phase, zone);

        // SUMMER -> FALL or WINTER
        if (isSummerState(currentBlock)) {

            if (fallOutdated) {
                Block replacement = getWinterState(currentBlock);

                if (replacement != null) {
                    replaceLeaves(state, world, pos, replacement);
                }

                return;
            }

            if (summerOutdated) {
                Block replacement = getFallState(currentBlock);

                if (replacement != null) {
                    replaceLeaves(state, world, pos, replacement);
                }
            }

            return;
        }

        // FALL -> WINTER or SUMMER
        if (isFallState(currentBlock)) {

            if (fallOutdated) {
                Block replacement = getWinterState(currentBlock);

                if (replacement != null) {
                    replaceLeaves(state, world, pos, replacement);
                }

                return;
            }

            if (winterOutdated) {
                Block replacement = getSummerState(currentBlock);

                if (replacement != null) {
                    replaceLeaves(state, world, pos, replacement);
                }
            }

            return;
        }

        // WINTER -> SUMMER or FALL
        if (isWinterState(currentBlock)) {

            // Winter is still the appropriate stage.
            if (fallOutdated) {
                return;
            }

            if (winterOutdated) {
                Block replacement = getSummerState(currentBlock);

                if (replacement != null) {
                    replaceLeaves(state, world, pos, replacement);
                }

                return;
            }

            if (summerOutdated) {
                Block replacement = getFallState(currentBlock);

                if (replacement != null) {
                    replaceLeaves(state, world, pos, replacement);
                }
            }

            return;
        }

    }

    private void replaceLeaves(BlockState state, ServerWorld world,
                               BlockPos pos, Block replacement) {

        world.setBlockState(pos, replacement.getDefaultState()
                .with(DISTANCE, state.get(DISTANCE)).with(PERSISTENT, state.get(PERSISTENT)), 3);
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }
}
