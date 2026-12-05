package com.caiocesarmods.caioclimates.block.SeasonalLeaves;

import net.minecraft.block.BlockState;
import net.minecraft.block.IGrowable;
import net.minecraft.block.LeavesBlock;
import net.minecraft.state.IntegerProperty;
import net.minecraft.state.properties.BlockStateProperties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;

import java.util.Random;

//Stage 0 = buds appear
//Stage 1 = flower opens
//Examples: Machillus and pohutukawa
public class BuddingLeavesBlock extends LeavesBlock implements IGrowable {
    public static final IntegerProperty AGE = BlockStateProperties.AGE_0_1;

    public BuddingLeavesBlock(LeavesBlock.Properties builder) {
        super(builder);
        this.setDefaultState(this.getDefaultState().with(AGE, 0));

    }

    //If (age = 0 && climateUnsuitable) {return to lastStage}

    @Override
    public boolean canGrow(IBlockReader worldIn, BlockPos pos, BlockState state, boolean isClient) {
       //If climate is suitable (zone 11 to bellow = flowering // if it is zone 12 = randomTick to nextState when in age 0)
        return false;
    }

    @Override
    public boolean canUseBonemeal(World worldIn, Random rand, BlockPos pos, BlockState state) {
        return false;
    }

    @Override
    public void grow(ServerWorld worldIn, Random rand, BlockPos pos, BlockState state) {

    }
}
