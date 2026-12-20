package com.caiocesarmods.caioclimates.block.SeasonalLeaves;

import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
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

public class EvergreenLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> frostDamage;
    private final BiPredicate<ServerWorld, BlockPos> winterDamageZone;

    public EvergreenLeaves(Properties properties, Supplier<Block> frostDamage,
                           BiPredicate<ServerWorld, BlockPos> winterDamageZone) {
        super(properties);
        this.frostDamage = frostDamage;
        this.winterDamageZone = winterDamageZone;
    }

    private boolean doesWinterCauseFrostDamage(ServerWorld world, BlockPos pos) {
        return winterDamageZone.test(world, pos);
    }

    private static boolean isSummerColdBurning(World world, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));
        return heat == SummerHeat.ICY;
    }

    public boolean ticksRandomly(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        String currentSeason = Season.getSeason(worldIn.getDayTime());
        String currentPhase = SeasonalPhase.getPhase(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        if (frostDamage != null && ("WINTER".equals(currentSeason) &&
                doesWinterCauseFrostDamage(worldIn, pos) || isSummerColdBurning(worldIn, pos))
                && random.nextInt(15) == 0) {

            BlockState newState = frostDamage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);
        }
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }
}
