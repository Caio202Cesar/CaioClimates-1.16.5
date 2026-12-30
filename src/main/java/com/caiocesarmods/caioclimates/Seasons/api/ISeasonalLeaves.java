package com.caiocesarmods.caioclimates.Seasons.api;

import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.server.ServerWorld;

public interface ISeasonalLeaves {

    void synchronizeSeason(BlockState state, ServerWorld world, BlockPos pos, SeasonalPhase phase);
}
