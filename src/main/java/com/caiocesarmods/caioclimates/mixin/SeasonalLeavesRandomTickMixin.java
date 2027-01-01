package com.caiocesarmods.caioclimates.mixin;

import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPatternRegistry;
import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Seasons.ISeasonalLeaves;
import com.caiocesarmods.caioclimates.Seasons.SeasonTransitionManager;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.block.ModBlocks;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.item.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeavesBlock;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Random;

import static com.caiocesarmods.caioclimates.Seasons.SeasonTransitionManager.shouldAdvanceToFall;
import static net.minecraft.block.LeavesBlock.DISTANCE;
import static net.minecraft.block.LeavesBlock.PERSISTENT;

@Mixin(LeavesBlock.class)
public abstract class SeasonalLeavesRandomTickMixin implements ISeasonalLeaves {

    @Inject(
            method = "ticksRandomly",
            at = @At("HEAD"),
            cancellable = true
    )
    private void makeBirchLeavesRandomTick(
            CallbackInfoReturnable<Boolean> cir) {

        LeavesBlock block = (LeavesBlock) (Object) this;

        if (block == Blocks.BIRCH_LEAVES) {
            cir.setReturnValue(true);
        }
    }

    @Inject(
            method = "randomTick",
            at = @At("HEAD")
    )
    private void birchLeavesSeasonalTick(BlockState state, ServerWorld worldIn,
                                         BlockPos pos, Random random, CallbackInfo ci) {

        if (state.getBlock() != Blocks.BIRCH_LEAVES) {
            return;
        }

        SeasonalPhase phase = SeasonalPhase.getPhase(worldIn.getDayTime());

        int zone = HardinessZones.getZone(worldIn, pos);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        if (shouldAdvanceToFall(phase, zone, random, true)) {

            worldIn.setBlockState(pos, ModBlocks.BIRCH_FALL_LEAVES.get().getDefaultState()
                    .with(DISTANCE, distance).with(PERSISTENT, persistent), 3);

        }

        //Leaf kill
        Season currentSeason = Season.getSeason(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        boolean nether = biome.getCategory() == Biome.Category.NETHER;

        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(worldIn, pos));

        boolean winterHarmLeaves = (currentSeason == Season.WINTER) && zone < 2;
        boolean summerColdHarmLeaves = heat == SummerHeat.ICY;
        boolean scorchingSummer = heat == SummerHeat.SCORCHING || heat == SummerHeat.UNBEARABLE;

        boolean canBeFrostDamaged = winterHarmLeaves || summerColdHarmLeaves;

        boolean doesSummerCauseScorching = currentSeason == Season.SUMMER && scorchingSummer;

        if ((canBeFrostDamaged && random.nextInt(25) == 0) //cold damage
                || (nether && random.nextInt(2) == 0) //nether heat damage
                || (doesSummerCauseScorching && random.nextInt(25) == 0)) {

            worldIn.setBlockState(pos, ModBlocks.SCORCHED_SMALL_BROAD_LEAVES.get().getDefaultState()
                    .with(DISTANCE, distance).with(PERSISTENT, persistent), 3);
        }
    }

    @Inject(
            method = "ticksRandomly",
            at = @At("HEAD"),
            cancellable = true
    )
    private void makeDarkOakLeavesRandomTick(
            CallbackInfoReturnable<Boolean> cir) {

        LeavesBlock block = (LeavesBlock) (Object) this;

        if (block == Blocks.DARK_OAK_LEAVES) {
            cir.setReturnValue(true);
        }
    }

    @Inject(
            method = "randomTick",
            at = @At("HEAD")
    )
    private void darkOakLeavesSeasonalTick(BlockState state, ServerWorld worldIn, BlockPos pos,
                                           Random random, CallbackInfo ci) {

        if (state.getBlock() != Blocks.DARK_OAK_LEAVES) {
            return;
        }

        SeasonalPhase phase = SeasonalPhase.getPhase(worldIn.getDayTime());

        int zone = HardinessZones.getZone(worldIn, pos);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        if (shouldAdvanceToFall(phase, zone, random, true)) {

            int dropCount = random.nextInt(2);

            ItemStack itemStack = new ItemStack(ModItems.DARK_OAK_ACORN.get(), dropCount);
            ItemEntity itemEntity = new ItemEntity(worldIn, pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, itemStack);

            worldIn.addEntity(itemEntity);

            worldIn.setBlockState(pos, ModBlocks.DARK_OAK_FALL_LEAVES.get().getDefaultState()
                    .with(DISTANCE, distance).with(PERSISTENT, persistent), 3);

            return;
        }

        //Leaf kill
        Season currentSeason = Season.getSeason(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        boolean nether = biome.getCategory() == Biome.Category.NETHER;

        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(worldIn, pos));

        boolean winterHarmLeaves = (currentSeason == Season.WINTER) && zone < 3;
        boolean summerColdHarmLeaves = heat == SummerHeat.ICY;
        boolean scorchingSummer = heat == SummerHeat.SCORCHING || heat == SummerHeat.UNBEARABLE;

        boolean canBeFrostDamaged = winterHarmLeaves || summerColdHarmLeaves;

        boolean doesSummerCauseScorching = currentSeason == Season.SUMMER && scorchingSummer;

        if ((canBeFrostDamaged && random.nextInt(25) == 0) //cold damage
                || (nether && random.nextInt(2) == 0) //nether heat damage
                || (doesSummerCauseScorching && random.nextInt(25) == 0)) {

            worldIn.setBlockState(pos, ModBlocks.SCORCHED_LARGE_BROAD_LEAVES.get().getDefaultState()
                    .with(DISTANCE, distance).with(PERSISTENT, persistent), 3);
        }
    }

    @Inject(
            method = "ticksRandomly",
            at = @At("HEAD"),
            cancellable = true
    )
    private void makeOakLeavesRandomTick(
            CallbackInfoReturnable<Boolean> cir) {

        LeavesBlock block = (LeavesBlock) (Object) this;

        if (block == Blocks.OAK_LEAVES) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "randomTick",
            at = @At("HEAD"))

    private void oakLeavesSeasonalTick(BlockState state, ServerWorld worldIn, BlockPos pos,
                                       Random random, CallbackInfo ci) {

        if (state.getBlock() != Blocks.OAK_LEAVES) {
            return;
        }

        SeasonalPhase phase = SeasonalPhase.getPhase(worldIn.getDayTime());

        int zone = HardinessZones.getZone(worldIn, pos);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        if (shouldAdvanceToFall(phase, zone, random, true)) {

            int dropCount = random.nextInt(2);

            ItemStack itemStack = new ItemStack(ModItems.OAK_ACORN.get(), dropCount);
            ItemEntity itemEntity = new ItemEntity(worldIn, pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, itemStack);

            worldIn.addEntity(itemEntity);

            worldIn.setBlockState(pos, ModBlocks.OAK_FALL_LEAVES.get().getDefaultState()
                    .with(DISTANCE, distance).with(PERSISTENT, persistent), 3);

        }

        //Leaf kill
        Season currentSeason = Season.getSeason(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        boolean nether = biome.getCategory() == Biome.Category.NETHER;

        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(worldIn, pos));

        boolean winterHarmLeaves = (currentSeason == Season.WINTER) && zone < 3;
        boolean summerColdHarmLeaves = heat == SummerHeat.ICY;
        boolean scorchingSummer = heat == SummerHeat.SCORCHING || heat == SummerHeat.UNBEARABLE;

        boolean canBeFrostDamaged = winterHarmLeaves || summerColdHarmLeaves;

        boolean doesSummerCauseScorching = currentSeason == Season.SUMMER && scorchingSummer;

        if ((canBeFrostDamaged && random.nextInt(25) == 0) //cold damage
                || (nether && random.nextInt(2) == 0) //nether heat damage
                || (doesSummerCauseScorching && random.nextInt(25) == 0)) {

            worldIn.setBlockState(pos, ModBlocks.SCORCHED_LARGE_BROAD_LEAVES.get().getDefaultState()
                    .with(DISTANCE, distance).with(PERSISTENT, persistent), 3);
        }
    }

    @Inject(method = "ticksRandomly", at = @At("HEAD"), cancellable = true)
    private void makeAcaciaLeavesRandomTick(
            CallbackInfoReturnable<Boolean> cir) {

        LeavesBlock block = (LeavesBlock) (Object) this;

        if (block == Blocks.ACACIA_LEAVES) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "randomTick", at = @At("HEAD"))
    private void acaciaLeavesSeasonalTick(BlockState state, ServerWorld world, BlockPos pos,
                                          Random random, CallbackInfo ci) {

        if (state.getBlock() != Blocks.ACACIA_LEAVES) {
            return;
        }

        Biome biome = world.getBiome(pos);
        DroughtPattern pattern = DroughtPatternRegistry.get(biome);

        if (pattern == null) {
            return;
        }

        SeasonalPhase phase = SeasonalPhase.getPhase(world.getDayTime());
        float temp = biome.getTemperature(pos);

        float rainChance = pattern.getRainChance(SeasonalPhase.valueOf(String.valueOf(phase)));
        float dryness = 1.0F - rainChance;

        int distance = state.get(DISTANCE);
        boolean persistent = state.get(PERSISTENT);

        //Pattern for tropical climates
        if (temp > 0.9F) {
            if (dryness > 0.90F && random.nextFloat() < dryness) {

                world.setBlockState(pos, ModBlocks.ACACIA_BRANCHES.get().getDefaultState()
                                .with(DISTANCE, distance).with(PERSISTENT, persistent),
                        3
                );
            }
        }

        //Leaf kill
        Season currentSeason = Season.getSeason(world.getDayTime());

        boolean nether = biome.getCategory() == Biome.Category.NETHER;

        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));

        int zone = HardinessZones.getZone(world, pos);

        boolean winterHarmLeaves = (currentSeason == Season.WINTER) && zone < 9;
        boolean summerColdHarmLeaves = heat == SummerHeat.ICY
                || heat == SummerHeat.TUNDRA_COLD || heat == SummerHeat.COOLER;
        boolean canBeFrostDamaged = winterHarmLeaves || summerColdHarmLeaves;

        boolean scorchingSummer = heat == SummerHeat.UNBEARABLE;

        boolean doesSummerCauseScorching = currentSeason == Season.SUMMER && scorchingSummer;

        if ((canBeFrostDamaged && random.nextInt(25) == 0) //cold damage
                || (nether && random.nextInt(2) == 0) //nether heat damage
                || (doesSummerCauseScorching && random.nextInt(25) == 0)) {

            world.setBlockState(pos, ModBlocks.SCORCHED_SMALL_BROAD_LEAVES.get().getDefaultState()
                    .with(DISTANCE, distance).with(PERSISTENT, persistent), 3);
        }
    }

    @Inject(
            method = "ticksRandomly",
            at = @At("HEAD"),
            cancellable = true
    )
    private void makeJungleLeavesRandomTick(
            CallbackInfoReturnable<Boolean> cir) {

        LeavesBlock block = (LeavesBlock) (Object) this;

        if (block == Blocks.JUNGLE_LEAVES) {
            cir.setReturnValue(true);
        }
    }

    @Inject(
            method = "randomTick",
            at = @At("HEAD")
    )
    private void jungleLeavesSeasonalTick(BlockState state, ServerWorld world,
                                         BlockPos pos, Random random, CallbackInfo ci) {

        Biome biome = world.getBiome(pos);

        if (state.getBlock() != Blocks.JUNGLE_LEAVES) {
            return;
        }

        int distance = state.get(DISTANCE);
        boolean persistent = state.get(PERSISTENT);

        //Leaf kill
        Season currentSeason = Season.getSeason(world.getDayTime());

        boolean nether = biome.getCategory() == Biome.Category.NETHER;

        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));

        int zone = HardinessZones.getZone(world, pos);

        boolean winterHarmLeaves = (currentSeason == Season.WINTER) && zone < 10;
        boolean summerColdHarmLeaves = heat == SummerHeat.ICY
                || heat == SummerHeat.TUNDRA_COLD
                || heat == SummerHeat.COOLER;

        boolean canBeFrostDamaged = winterHarmLeaves || summerColdHarmLeaves;

        boolean scorchingSummer = heat == SummerHeat.SCORCHING || heat == SummerHeat.UNBEARABLE;

        boolean doesSummerCauseScorching = (currentSeason == Season.SUMMER) && scorchingSummer;

        if ((canBeFrostDamaged && random.nextInt(25) == 0) //cold damage
                || (nether && random.nextInt(2) == 0) //nether heat damage
                || (doesSummerCauseScorching && random.nextInt(25) == 0)) {

            world.setBlockState(pos, ModBlocks.SCORCHED_LARGE_BROAD_LEAVES.get().getDefaultState()
                    .with(DISTANCE, distance).with(PERSISTENT, persistent), 3);
        }
    }

    /// Seasonal Syncronization
    @Unique
    private boolean isSummerState(Block block) {
        return block == Blocks.OAK_LEAVES || block == Blocks.BIRCH_LEAVES || block == Blocks.DARK_OAK_LEAVES;
    }

    @Unique
    private boolean isFallState(Block block) {
        return block == ModBlocks.OAK_FALL_LEAVES.get() || block == ModBlocks.BIRCH_FALL_LEAVES.get() || block == ModBlocks.DARK_OAK_FALL_LEAVES.get();
    }

    @Unique
    private boolean isWinterState(Block block) {
        return block == ModBlocks.OAK_BRANCHES.get() || block == ModBlocks.BIRCH_BRANCHES.get() || block == ModBlocks.DARK_OAK_BRANCHES.get();
    }

    @Unique
    private Block getFallState(Block block) {
        if (block == Blocks.OAK_LEAVES || block == ModBlocks.OAK_BRANCHES.get()) {
            return ModBlocks.OAK_FALL_LEAVES.get();
        }

        if (block == Blocks.BIRCH_LEAVES || block == ModBlocks.BIRCH_BRANCHES.get()) {
            return ModBlocks.BIRCH_FALL_LEAVES.get();
        }

        if (block == Blocks.DARK_OAK_LEAVES || block == ModBlocks.DARK_OAK_BRANCHES.get()) {
            return ModBlocks.DARK_OAK_FALL_LEAVES.get();
        }

        return null;
    }

    @Unique
    private Block getWinterState(Block block) {
        if (block == Blocks.OAK_LEAVES || block == ModBlocks.OAK_FALL_LEAVES.get()) {
            return ModBlocks.OAK_BRANCHES.get();
        }

        if (block == Blocks.BIRCH_LEAVES || block == ModBlocks.BIRCH_FALL_LEAVES.get()) {
            return ModBlocks.BIRCH_BRANCHES.get();
        }

        if (block == Blocks.DARK_OAK_LEAVES || block == ModBlocks.DARK_OAK_FALL_LEAVES.get()) {
            return ModBlocks.DARK_OAK_BRANCHES.get();
        }

        return null;
    }

    @Unique
    private Block getSummerState(Block block) {
        if (block == ModBlocks.OAK_FALL_LEAVES.get() || block == ModBlocks.OAK_BRANCHES.get()) {
            return Blocks.OAK_LEAVES;
        }

        if (block == ModBlocks.BIRCH_FALL_LEAVES.get() || block == ModBlocks.BIRCH_BRANCHES.get()) {
            return Blocks.BIRCH_LEAVES;
        }

        if (block == ModBlocks.DARK_OAK_FALL_LEAVES.get() || block == ModBlocks.DARK_OAK_BRANCHES.get()) {
            return Blocks.DARK_OAK_LEAVES;
        }

        return null;
    }

    @Override
    public void synchronizeSeason(BlockState state, ServerWorld world, BlockPos pos, SeasonalPhase phase) {

        int zone = HardinessZones.getZone(world, pos);
        Block currentBlock = state.getBlock();

        boolean summerOutdated =
                SeasonTransitionManager.isSummerStageOutdated(phase, zone);

        boolean fallOutdated =
                SeasonTransitionManager.isFallStageOutdated(phase, zone);

        boolean winterOutdated =
                SeasonTransitionManager.isWinterStageOutdated(phase, zone);

        // SUMMER -> FALL or WINTER
        if (isSummerState(currentBlock)) {

            if (fallOutdated) {
                Block replacement = getWinterState(currentBlock);

                if (replacement != null) {
                    replaceLeaves(state, world, pos, replacement);
                }

                return;
            }

            if (summerOutdated) {
                Block replacement = getFallState(currentBlock);

                if (replacement != null) {
                    replaceLeaves(state, world, pos, replacement);
                }
            }

            return;
        }

        // FALL -> WINTER or SUMMER
        if (isFallState(currentBlock)) {

            if (fallOutdated) {
                Block replacement = getWinterState(currentBlock);

                if (replacement != null) {
                    replaceLeaves(state, world, pos, replacement);
                }

                return;
            }

            if (winterOutdated) {
                Block replacement = getSummerState(currentBlock);

                if (replacement != null) {
                    replaceLeaves(state, world, pos, replacement);
                }
            }

            return;
        }

        // WINTER -> SUMMER or FALL
        if (isWinterState(currentBlock)) {

            // Winter is still the appropriate stage.
            if (fallOutdated) {
                return;
            }

            if (winterOutdated) {
                Block replacement = getSummerState(currentBlock);

                if (replacement != null) {
                    replaceLeaves(state, world, pos, replacement);
                }

                return;
            }

            if (summerOutdated) {
                Block replacement = getFallState(currentBlock);

                if (replacement != null) {
                    replaceLeaves(state, world, pos, replacement);
                }
            }

            return;
        }
    }

    @Unique
    private void replaceLeaves(BlockState state, ServerWorld world,
                               BlockPos pos, Block replacement) {

        world.setBlockState(pos, replacement.getDefaultState()
                .with(DISTANCE, state.get(DISTANCE)).with(PERSISTENT, state.get(PERSISTENT)), 3);
    }
}
