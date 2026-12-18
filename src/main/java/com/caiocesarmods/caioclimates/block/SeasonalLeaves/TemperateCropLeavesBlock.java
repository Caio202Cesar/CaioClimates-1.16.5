package com.caiocesarmods.caioclimates.block.SeasonalLeaves;

import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.TemperateFruitSeasonalPhases;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.block.*;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.state.IntegerProperty;
import net.minecraft.state.StateContainer;
import net.minecraft.state.properties.BlockStateProperties;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Hand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;

import java.util.Random;
import java.util.function.Supplier;

//Stage 0 = appear normal leaves
//Stage 1 = fruit start growing/appears small and green on tree
//Stage 2 = green fruit
//Stage 3 = ripe fruit
public class TemperateCropLeavesBlock extends LeavesBlock implements IGrowable {
    public static final IntegerProperty AGE = BlockStateProperties.AGE_0_3;
    private final Supplier<Block> nextStage;
    private final Supplier<Item> fruitItem;
    private final boolean shouldKeepFruit;

    public TemperateCropLeavesBlock(Properties builder,
                                    Supplier<Block> nextStage,
                                    Supplier<Item> fruitItem,
                                    boolean shouldKeepFruit) {
        super(builder);
        this.setDefaultState(this.getDefaultState().with(AGE, 0));
        this.nextStage = nextStage;
        this.fruitItem = fruitItem;
        this.shouldKeepFruit = shouldKeepFruit;
    }

    public IntegerProperty getAgeProperty() {
        return AGE;
    }

    public int getMaxAge() {
        return 3;
    }

    protected int getAge(BlockState state) {
        return state.get(this.getAgeProperty());
    }

    public BlockState withAge(BlockState state, int age) {
        return state.with(AGE, age);
    }

    public boolean isMaxAge(BlockState state) {
        return state.get(this.getAgeProperty()) >= this.getMaxAge();
    }

    @Override
    public boolean ticksRandomly(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        super.randomTick(state, worldIn, pos, random); // keeps leaf decay working

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        String currentSeason = Season.getSeason(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        int age = state.get(AGE);

        //Summer
        if (age < getMaxAge() && "SUMMER".equals(currentSeason)) {
            worldIn.setBlockState(pos, withAge(state, age + 1), 2);
            return;
        }

        //Fall
        if ("FALL".equals(currentSeason)) {
            if (age < getMaxAge()) {

                worldIn.setBlockState(pos, withAge(state, age + 1), 2);
                return;

            } else if (age == getMaxAge()) {
                if (nextStage != null) {
                    if (temp < 0.89F && random.nextInt(45) == 0) {

                        BlockState newState = nextStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance)
                                .with(LeavesBlock.PERSISTENT, persistent);

                        worldIn.setBlockState(pos, newState, 2);

                        if (!shouldKeepFruit) {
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
                    } else if (temp < 0.79F && random.nextInt(25) == 0) {

                        BlockState newState = nextStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance)
                                .with(LeavesBlock.PERSISTENT, persistent);

                        worldIn.setBlockState(pos, newState, 2);

                        if (!shouldKeepFruit) {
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
                    } else if (temp < 0.69F && random.nextInt(15) == 0) {

                        BlockState newState = nextStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance)
                                .with(LeavesBlock.PERSISTENT, persistent);

                        worldIn.setBlockState(pos, newState, 2);

                        if (!shouldKeepFruit) {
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

                    else if (temp < 0.49F && random.nextInt(5) == 0) {

                        BlockState newState = nextStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance)
                                .with(LeavesBlock.PERSISTENT, persistent);

                        worldIn.setBlockState(pos, newState, 2);

                        if (!shouldKeepFruit) {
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
        }

        //Winter
        if ("WINTER".equals(currentSeason) && nextStage != null && random.nextInt(2) == 0) {
            if (age < getMaxAge()) {

                BlockState newState = nextStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance)
                        .with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);

            }

            else if (age == getMaxAge()) {

                BlockState newState = nextStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance)
                        .with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);

                if (!shouldKeepFruit) {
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

    @Override
    public ActionResultType onBlockActivated(BlockState state, World worldIn, BlockPos pos, PlayerEntity player, Hand handIn, BlockRayTraceResult hit) {
        if (!worldIn.isRemote && isMaxAge(state)) {

            int distance = state.get(LeavesBlock.DISTANCE);
            boolean persistent = state.get(LeavesBlock.PERSISTENT);

            Item item = fruitItem.get();
            ItemEntity itemEntity = new ItemEntity(worldIn, pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, item.getDefaultInstance());

            worldIn.addEntity(itemEntity);

            BlockState newState = nextStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
            worldIn.setBlockState(pos, newState, 2);

            worldIn.playSound(null, pos, SoundEvents.BLOCK_GRASS_BREAK, SoundCategory.BLOCKS, 1.0F, 1.0F);

        }
        return ActionResultType.SUCCESS;
    }

    public void grow(World worldIn, BlockPos pos, BlockState state) {
        int i = this.getAge(state) + this.getBonemealAgeIncrease(worldIn);
        int j = this.getMaxAge();
        if (i > j) {
            i = j;
        }

        worldIn.setBlockState(pos, this.withAge(state, i), 2);
    }

    protected int getBonemealAgeIncrease(World worldIn) {
        return MathHelper.nextInt(worldIn.rand, 2, 5);
    }

    @Override
    protected void fillStateContainer(StateContainer.Builder<Block, BlockState> builder) {
        super.fillStateContainer(builder);
        builder.add(AGE);
    }

    @Override
    public boolean canGrow(IBlockReader worldIn, BlockPos pos, BlockState state, boolean isClient) {
        if (isClient || !(worldIn instanceof World)) {
            return false;
        }

        return isHarvestSeason((World) worldIn) && !isMaxAge(state);
    }

    @Override
    public boolean canUseBonemeal(World worldIn, Random rand, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void grow(ServerWorld worldIn, Random rand, BlockPos pos, BlockState state) {
        if (!isHarvestSeason(worldIn)) {
                return;}

        int i = this.getAge(state) + this.getBonemealAgeIncrease(worldIn);
        int j = this.getMaxAge();

        if (i > j) {
            i = j;
        }

            worldIn.setBlockState(pos, this.withAge(state, i), 2);
    }
}

