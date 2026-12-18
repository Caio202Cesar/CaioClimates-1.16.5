package com.caiocesarmods.caioclimates.block.SeasonalLeaves;

import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.IForgeShearable;

import java.util.Random;
import java.util.function.BiPredicate;
import java.util.function.Supplier;

public class TemperateDeciduousLeaves  extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> fallStage;
    private final Supplier<Block> frostDamage;
    private final BiPredicate<ServerWorld, BlockPos> winterDamageZone;

    public TemperateDeciduousLeaves(Properties properties, Supplier<Block> fallStage, Supplier<Block> frostDamage,
                                    BiPredicate<ServerWorld, BlockPos> winterDamageZone) {
        super(properties);
        this.fallStage = fallStage;
        this.frostDamage = frostDamage;
        this.winterDamageZone = winterDamageZone;
    }

    private boolean doesWinterCauseFrostDamage(ServerWorld world, BlockPos pos) {
        return winterDamageZone.test(world, pos);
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

        //Subtropical biomes
        if (fallStage != null) {
            //Zone 10
            if (temp > 0.85F && temp < 0.89F) {
                if (("LATE_FALL".equals(currentPhase) && random.nextInt(65) == 0)
                        || ("WINTER".equals(currentPhase) && random.nextInt(25) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }

            //Zone 9
            if (temp > 0.8F && temp < 0.84F) {
                if (("LATE_FALL".equals(currentPhase) && random.nextInt(45) == 0)
                        || ("WINTER".equals(currentPhase) && random.nextInt(15) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }

            //Zone 8
            if (temp > 0.75F && temp < 0.84F) {
                if (("MID_FALL".equals(currentPhase) && random.nextInt(75) == 0)
                        || ("LATE_FALL".equals(currentPhase) && random.nextInt(35) == 0)
                        || ("WINTER".equals(currentPhase) && random.nextInt(5) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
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
