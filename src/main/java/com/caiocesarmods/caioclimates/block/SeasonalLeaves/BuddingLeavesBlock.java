package com.caiocesarmods.caioclimates.block.SeasonalLeaves;

import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Climate.Seasons.Season;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.IGrowable;
import net.minecraft.block.LeavesBlock;
import net.minecraft.state.IntegerProperty;
import net.minecraft.state.StateContainer;
import net.minecraft.state.properties.BlockStateProperties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;

import java.util.Random;
import java.util.function.BiPredicate;
import java.util.function.Supplier;

//Stage 0 = buds appear
//Stage 1 = flower opens
//Examples: Machillus
public class BuddingLeavesBlock extends LeavesBlock implements IGrowable {
    public static final IntegerProperty AGE = BlockStateProperties.AGE_0_1;
    private final Supplier<Block> nextStage;
    private final Supplier<Block> frostDamage;
    private final BiPredicate<ServerWorld, BlockPos> floweringCondition;
    private final BiPredicate<ServerWorld, BlockPos> winterDamageZone;

    public BuddingLeavesBlock(LeavesBlock.Properties builder, Supplier<Block> nextStage, Supplier<Block> frostDamage,
                              BiPredicate<ServerWorld, BlockPos> floweringCondition,
                              BiPredicate<ServerWorld, BlockPos> winterDamageZone) {
        super(builder);
        this.setDefaultState(this.getDefaultState().with(AGE, 0));
        this.nextStage = nextStage;
        this.frostDamage = frostDamage;
        this.floweringCondition = floweringCondition;
        this.winterDamageZone = winterDamageZone;

    }

    private boolean isClimateSuitable(ServerWorld world, BlockPos pos) {
        return floweringCondition == null || floweringCondition.test(world, pos);
    }

    private boolean doesWinterCauseFrostDamage(ServerWorld world, BlockPos pos) {
        return winterDamageZone.test(world, pos);
    }

    public IntegerProperty getAgeProperty() {
        return AGE;
    }

    public int getMaxAge() {
        return 1;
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

    private static boolean isSummerColdBurning(World world, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));
        return heat == SummerHeat.ICY || heat == SummerHeat.TUNDRA_COLD;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        super.randomTick(state, worldIn, pos, random); // keeps leaf decay working

        int age = state.get(AGE);
        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        if (nextStage != null) {
            if (!isClimateSuitable(worldIn, pos) && age == 0 && random.nextInt(55) == 0 ||
                    isMaxAge(state) && random.nextInt(255) == 0) {

                BlockState newState = nextStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }

            worldIn.setBlockState(pos, withAge(state, getMaxAge()), 2);

        }

        Season currentSeason = Season.getSeason(worldIn.getDayTime());

        if (frostDamage != null && (currentSeason == Season.WINTER &&
                doesWinterCauseFrostDamage(worldIn, pos) || isSummerColdBurning(worldIn, pos))
                && random.nextInt(15) == 0) {

            BlockState newState = frostDamage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);
        }
    }

    //If (age = 0 && climateUnsuitable) {return to lastStage}
    @Override
    public boolean canGrow(IBlockReader worldIn, BlockPos pos, BlockState state, boolean isClient) {
       //If climate is suitable (zone 11 to bellow = flowering // if it is zone 12 = randomTick to nextState when in age 0)
        return worldIn instanceof ServerWorld
                && isClimateSuitable((ServerWorld) worldIn, pos);
    }

    @Override
    public boolean canUseBonemeal(World worldIn, Random rand, BlockPos pos, BlockState state) {
        return true;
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
    public void grow(ServerWorld worldIn, Random rand, BlockPos pos, BlockState state) {
        this.grow(worldIn, pos, state);
    }
}
