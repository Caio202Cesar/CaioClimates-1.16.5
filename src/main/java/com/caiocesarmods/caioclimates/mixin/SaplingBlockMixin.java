package com.caiocesarmods.caioclimates.mixin;

import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Climate.HardinessZones.PlantClimateConditions;
import com.caiocesarmods.caioclimates.Seasons.Season;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.SaplingBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Random;

import static com.caiocesarmods.caioclimates.Climate.HardinessZones.PlantClimateConditions.isProtectedByLeaves;

@Mixin(SaplingBlock.class)
public abstract class SaplingBlockMixin {

    @Inject(
            method = "randomTick",
            at = @At("HEAD"),
            cancellable = true
    )
    private void restrictNaturalGrowth(BlockState state, ServerWorld world, BlockPos pos, Random random, CallbackInfo ci) {

        ResourceLocation sapling = state.getBlock().getRegistryName();
        String currentSeason = Season.getSeason(world.getDayTime());

        int zone = HardinessZones.getZone(world, pos);
        int minZone = PlantClimateConditions.getMinWinterHardinessForPlant(sapling);
        int minZoneSafeForSapling = PlantClimateConditions.getMinWinterHardinessForSapling(sapling);

        SummerHeat summerHeat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));
        SummerHeat maxHeatForSapling = PlantClimateConditions.getMaxSummerHeatForSapling(sapling);

        boolean tooColdWinter = zone < minZone;
        boolean tooColdWinterForUnshelteredSapling = zone < minZoneSafeForSapling;
        boolean tooHotSummerForUnshelteredSapling = summerHeat.ordinal() > maxHeatForSapling.ordinal();

        boolean needsShelteringFromCanopy = PlantClimateConditions.doesSaplingNeedCanopySheltering(sapling, world, pos);

        if (sapling == null || !PlantClimateConditions.isRegistered(sapling)) {
            return;
        }

        if (!PlantClimateConditions.isSuitable(sapling, world, pos)) {
            ci.cancel();
            return;
        }

        //Sapling kill by frost
        if ("WINTER".equals(currentSeason) && tooColdWinter && tooColdWinterForUnshelteredSapling && random.nextInt(10) == 0) {
            world.setBlockState(pos, Blocks.DEAD_BUSH.getDefaultState());
            return;
        }

        //Sapling kill by heat
        if ("SUMMER".equals(currentSeason) && tooHotSummerForUnshelteredSapling && random.nextInt(10) == 0) {
            world.setBlockState(pos, Blocks.DEAD_BUSH.getDefaultState());
            return;
        }

        if (needsShelteringFromCanopy && !isProtectedByLeaves(world, pos)
                && ("SUMMER".equals(currentSeason) || "WINTER".equals(currentSeason)) && random.nextInt(10) == 0) {

            world.setBlockState(pos, Blocks.DEAD_BUSH.getDefaultState());
        }
    }

    @Inject(
            method = "canGrow",
            at = @At("HEAD"),
            cancellable = true
    )
    private void restrictGrowth(
            IBlockReader worldIn,
            BlockPos pos,
            BlockState state,
            boolean isClient,
            CallbackInfoReturnable<Boolean> cir
    ) {
        ResourceLocation sapling = state.getBlock().getRegistryName();

        if (sapling == null || !PlantClimateConditions.isRegistered(sapling)) {
            return;
        }

        if (!(worldIn instanceof World)) {
            cir.setReturnValue(false);
            return;
        }

        World world = (World) worldIn;

        if (!PlantClimateConditions.isSuitable(sapling, world, pos)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(
            method = "canUseBonemeal",
            at = @At("HEAD"),
            cancellable = true
    )
    private void restrictBonemeal(World world, Random random, BlockPos pos, BlockState state, CallbackInfoReturnable<Boolean> cir) {
        ResourceLocation sapling = state.getBlock().getRegistryName();

        if (!PlantClimateConditions.isRegistered(sapling)) {
            return;
        }

        if (!PlantClimateConditions.isSuitable(sapling, world, pos)) {
            cir.setReturnValue(false);
        }
    }
}
