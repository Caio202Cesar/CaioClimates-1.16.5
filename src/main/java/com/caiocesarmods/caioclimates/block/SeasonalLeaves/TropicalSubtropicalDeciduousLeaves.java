package com.caiocesarmods.caioclimates.block.SeasonalLeaves;

import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPatternRegistry;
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

public class TropicalSubtropicalDeciduousLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> nextStage;
    private final Supplier<Block> frostDamage;
    private final BiPredicate<ServerWorld, BlockPos> winterDamageZone;

    public TropicalSubtropicalDeciduousLeaves(Properties properties,
                                              Supplier<Block> nextStage,
                                              Supplier<Block> frostDamage,
                                              BiPredicate<ServerWorld, BlockPos> winterDamageZone) {
        super(properties);
        this.nextStage = nextStage;
        this.frostDamage = frostDamage;
        this.winterDamageZone = winterDamageZone;
    }

    private boolean doesWinterCauseFrostDamage(ServerWorld world, BlockPos pos) {
        return winterDamageZone.test(world, pos);
    }

    private static boolean isSummerColdBurning(World world, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));
        return heat == SummerHeat.ICY || heat == SummerHeat.TUNDRA_COLD || heat == SummerHeat.COOLER;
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
        String phase = SeasonalPhase.getPhase(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        DroughtPattern pattern = DroughtPatternRegistry.get(biome);

        //Pattern for tropical climates (dry season)
        if (temp > 0.9F) {

            if (pattern == null) {
                return;
            }

            float rainChance = pattern.getRainChance(SeasonalPhase.valueOf(phase));
            float dryness = 1.0F - rainChance;

            if (dryness > 0.85F && random.nextFloat() < dryness) {

                BlockState newState = nextStage.get().getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }
        }

        //Pattern for subtropical climates (cooler seasons)
        if (temp < 0.89F) {
            if ("FALL".equals(currentSeason) && nextStage != null && random.nextInt(155) == 0) {

                BlockState newState = nextStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }

            if ("WINTER".equals(currentSeason) && nextStage != null && random.nextInt(15) == 0) {

                BlockState newState = nextStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }
        }

        //Frost Damage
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
