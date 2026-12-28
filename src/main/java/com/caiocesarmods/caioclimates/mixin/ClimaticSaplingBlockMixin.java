package com.caiocesarmods.caioclimates.mixin;

import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Climate.HardinessZones.PlantClimateConditions;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.block.ModBlocks;
import com.caiocesarmods.caioclimates.block.Saplings.ClimaticSapling;
import net.minecraft.block.BambooSaplingBlock;
import net.minecraft.block.BlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Random;

@Mixin(ClimaticSapling.class)
public class ClimaticSaplingBlockMixin {

    @Inject(
            method = "randomTick",
            at = @At("HEAD"),
            cancellable = true
    )
    private void restrictNaturalGrowth(BlockState state, ServerWorld world, BlockPos pos, Random random, CallbackInfo ci) {

        ResourceLocation climaticSapling = state.getBlock().getRegistryName();
        String currentSeason = String.valueOf(Season.getSeason(world.getDayTime()));

        int zone = HardinessZones.getZone(world, pos);
        int minZone = PlantClimateConditions.getMinWinterHardinessForPlant(climaticSapling);
        int minZoneSafeForSapling = PlantClimateConditions.getMinWinterHardinessForSapling(climaticSapling);

        SummerHeat summerHeat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));
        SummerHeat maxHeatForSapling = PlantClimateConditions.getMaxSummerHeatForSapling(climaticSapling);

        boolean tooColdWinter = zone < minZone;
        boolean tooColdWinterForSapling = zone < minZoneSafeForSapling;
        boolean tooHotSummerForUnshelteredSapling = summerHeat.ordinal() > maxHeatForSapling.ordinal();

        if (climaticSapling == null || !PlantClimateConditions.isRegistered(climaticSapling)) {
            return;
        }

        if (!PlantClimateConditions.isSuitable(climaticSapling, world, pos)) {
            ci.cancel();
            return;
        }

        //Bamboo shoot kill by frost
        if ("WINTER".equals(currentSeason) && tooColdWinter && tooColdWinterForSapling && random.nextInt(13) == 0) {
            world.setBlockState(pos, ModBlocks.DEAD_BAMBOO_SHOOT.get().getDefaultState());
            return;
        }

        //Bamboo shoot kill by heat
        if ("SUMMER".equals(currentSeason) && tooHotSummerForUnshelteredSapling && random.nextInt(10) == 0) {
            world.setBlockState(pos, ModBlocks.DEAD_BAMBOO_SHOOT.get().getDefaultState());
        }
    }

    @Inject(
            method = "canGrow",
            at = @At("HEAD"),
            cancellable = true
    )
    private void restrictGrowth(IBlockReader worldIn, BlockPos pos, BlockState state,
                                boolean isClient, CallbackInfoReturnable<Boolean> cir) {

        ResourceLocation climaticSapling = state.getBlock().getRegistryName();

        if (climaticSapling == null || !PlantClimateConditions.isRegistered(climaticSapling)) {
            return;
        }

        if (!(worldIn instanceof World)) {
            cir.setReturnValue(false);
            return;
        }

        World world = (World) worldIn;

        if (!PlantClimateConditions.isSuitable(climaticSapling, world, pos)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(
            method = "canUseBonemeal",
            at = @At("HEAD"),
            cancellable = true
    )
    private void restrictBonemeal(World world, Random random, BlockPos pos, BlockState state, CallbackInfoReturnable<Boolean> cir) {
        ResourceLocation climaticSapling = state.getBlock().getRegistryName();

        if (!PlantClimateConditions.isRegistered(climaticSapling)) {
            return;
        }

        if (!PlantClimateConditions.isSuitable(climaticSapling, world, pos)) {
            cir.setReturnValue(false);
        }
    }
}
