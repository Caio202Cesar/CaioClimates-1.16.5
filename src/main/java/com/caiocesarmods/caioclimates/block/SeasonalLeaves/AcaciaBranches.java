package com.caiocesarmods.caioclimates.block.SeasonalLeaves;

import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPatternRegistry;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import com.caiocesarmods.caioclimates.block.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeavesBlock;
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

public class AcaciaBranches extends LeavesBlock implements IForgeShearable {
    private final Block nextStage;
    private final Supplier<Block> branchKill;
    private final Supplier<Block> branchBurn;
    private final BiPredicate<ServerWorld, BlockPos> winterDamageZone;
    private final SummerHeat minSummerHeat;
    private final SummerHeat maxSummerHeat;

    public AcaciaBranches(Properties properties, Block nextStage,
                          Supplier<Block> branchKill,
                          Supplier<Block> branchBurn,
                          BiPredicate<ServerWorld, BlockPos> winterDamageZone,
                          SummerHeat minSummerHeat, SummerHeat maxSummerHeat) {

        super(properties);
        this.nextStage = nextStage;
        this.branchKill = branchKill;
        this.branchBurn = branchBurn;
        this.winterDamageZone = winterDamageZone;
        this.minSummerHeat = minSummerHeat;
        this.maxSummerHeat = maxSummerHeat;
    }

    @Override
    public boolean ticksRandomly(BlockState state) {
        return true;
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

    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        Biome biome = worldIn.getBiome(pos);

        boolean nether = biome.getCategory() == Biome.Category.NETHER;

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        SeasonalPhase phase = SeasonalPhase.getPhase(worldIn.getDayTime());

        if (nextStage != null) {
            DroughtPattern pattern = DroughtPatternRegistry.get(biome);

            if (pattern == null) {
                return;
            }

            float rainChance = pattern.getRainChance(SeasonalPhase.valueOf(String.valueOf(phase)));

            if (rainChance > 0.50F && random.nextFloat() < rainChance) {

                BlockState newState = nextStage.getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);

            }
        }

        Season currentSeason = Season.getSeason(worldIn.getDayTime());

        if (branchKill != null) {
            //frost burn
            if (((currentSeason == Season.WINTER && doesWinterCauseFrostDamage(worldIn, pos))
                    || ((isSummerColdBurning(worldIn, pos)))) && random.nextInt(15) == 0) {

                BlockState newState = branchKill.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
                worldIn.setBlockState(pos, newState, 2);
            }

            //heat burn/scorching
            if (currentSeason == Season.SUMMER && doesSummerCauseScorching(worldIn, pos) && (random.nextInt(15) == 0)) {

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
    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    @Override
    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }
}