package com.caiocesarmods.caioclimates.block.SeasonalLeaves;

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
public class TemperateDeciduousLeaves  extends LeavesBlock implements IForgeShearable {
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

    /**
     * Performs a random tick on a block.
     *
     * @param state
     * @param worldIn
     * @param pos
     * @param random
     */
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
            if (temp > 0.75F && temp < 0.84F) {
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
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }
}
