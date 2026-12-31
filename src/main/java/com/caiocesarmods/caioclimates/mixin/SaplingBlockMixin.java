package com.caiocesarmods.caioclimates.mixin;

import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Climate.HardinessZones.TreeClimateConditions;
import com.caiocesarmods.caioclimates.Climate.Seasons.Season;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.SaplingBlock;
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

import static com.caiocesarmods.caioclimates.Climate.HardinessZones.TreeClimateConditions.isProtectedByLeaves;

@Mixin(SaplingBlock.class)
public abstract class SaplingBlockMixin {

    @Inject(
            method = "randomTick",
            at = @At("HEAD"),
            cancellable = true
    )

    private void restrictNaturalGrowth(BlockState state, ServerWorld world, BlockPos pos, Random random, CallbackInfo ci) {

        ResourceLocation sapling = state.getBlock().getRegistryName();

        if (sapling == null || !TreeClimateConditions.isRegistered(sapling)) {
            return;
        }

        Season currentSeason = Season.getSeason(world.getDayTime());

        int zone = HardinessZones.getZone(world, pos);

        int minZone = TreeClimateConditions.getMinWinterHardinessForPlant(sapling);
        int minZoneSafeForSapling = TreeClimateConditions.getMinWinterHardinessForSapling(sapling);

        boolean tooColdWinterForSapling = zone < minZoneSafeForSapling;

        //Sapling kill from frost
        if (currentSeason == Season.WINTER
                && tooColdWinterForSapling
                && random.nextInt(10) == 0) {

            world.setBlockState(pos, Blocks.DEAD_BUSH.getDefaultState());
            return;
        }



        SummerHeat summerHeat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));
        SummerHeat maxHeatForSapling = TreeClimateConditions.getMaxSummerHeatForSapling(sapling);

        boolean tooColdWinter = zone < minZone;
        boolean tooHotSummerForUnshelteredSapling = summerHeat.ordinal() > maxHeatForSapling.ordinal();

        boolean needsShelteringFromCanopy = TreeClimateConditions.doesSaplingNeedCanopySheltering(sapling, world, pos);



        if (!TreeClimateConditions.isSuitable(sapling, world, pos)) {
            ci.cancel();
            return;
        }

        //Sapling kill by heat
        if (currentSeason == Season.SUMMER && tooHotSummerForUnshelteredSapling && random.nextInt(10) == 0) {
            world.setBlockState(pos, Blocks.DEAD_BUSH.getDefaultState());
            return;
        }

        if (needsShelteringFromCanopy && !isProtectedByLeaves(world, pos)
                && (currentSeason == Season.SUMMER || currentSeason == Season.WINTER) && random.nextInt(10) == 0) {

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

        if (sapling == null || !TreeClimateConditions.isRegistered(sapling)) {
            return;
        }

        if (!(worldIn instanceof World)) {
            cir.setReturnValue(false);
            return;
        }

        World world = (World) worldIn;

        if (!TreeClimateConditions.isSuitable(sapling, world, pos)) {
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

        if (!TreeClimateConditions.isRegistered(sapling)) {
            return;
        }

        if (!TreeClimateConditions.isSuitable(sapling, world, pos)) {
            cir.setReturnValue(false);
        }
    }
}
