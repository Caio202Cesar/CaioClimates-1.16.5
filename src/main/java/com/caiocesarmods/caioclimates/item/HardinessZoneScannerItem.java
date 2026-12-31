package com.caiocesarmods.caioclimates.item;

import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.HardinessZones.TreeClimateConditions;
import net.minecraft.block.BlockState;
import net.minecraft.block.SaplingBlock;
import net.minecraft.block.VineBlock;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Set;

public class HardinessZoneScannerItem extends Item {
    public HardinessZoneScannerItem(Properties props) {
        super(props);
    }

    @Override
    public void addInformation(ItemStack stack, @Nullable World worldIn, List<ITextComponent> tooltip, ITooltipFlag flagIn) {
        super.addInformation(stack, worldIn, tooltip, flagIn);
        tooltip.add(new TranslationTextComponent("tooltip.caioclimates.hardiness_scanner").mergeStyle(TextFormatting.GOLD));

    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getHeldItem(hand);

        if (!world.isRemote) {

            // Raytrace (what player is looking at)
            RayTraceResult result = player.pick(5.0D, 0.0F, false);

            if (result.getType() == RayTraceResult.Type.BLOCK) {

                BlockRayTraceResult blockHit = (BlockRayTraceResult) result;
                BlockPos pos = blockHit.getPos();
                BlockState state = world.getBlockState(pos);

                // Check if it's a plant type
                if (state.getBlock() instanceof SaplingBlock ||
                        state.getBlock() instanceof VineBlock) {

                    ResourceLocation id = state.getBlock().getRegistryName();

                    if (id != null) {
                        int minWinterZone = TreeClimateConditions.getMinWinterHardinessForPlant(id);
                        int maxWinterZone = TreeClimateConditions.getMaxWinterHardinessForPlant(id);
                        int minSaplingWinterHardiness = TreeClimateConditions.getMinWinterHardinessForSapling(id);

                        float minDownfall = TreeClimateConditions.getMinDownfallForPlant(id);
                        float maxDownfall = TreeClimateConditions.getMaxDownfallForPlant(id);

                        SummerHeat minSummerTemperature = TreeClimateConditions.getMinSummerHeatForPlant(id);
                        SummerHeat maxSummerTemperature = TreeClimateConditions.getMaxSummerHeatForPlant(id);
                        SummerHeat maxSaplingSummerHeat = TreeClimateConditions.getMaxSummerHeatForSapling(id);

                        Biome.RainType unsuitableBaseRainType = TreeClimateConditions.getWrongRainTypeForPlant(id);

                        Set<DroughtPattern> unsuitableDroughtPatterns = TreeClimateConditions.getRestrictedDroughtPatternForPlant(id);

                        player.sendMessage(
                                new StringTextComponent("§aMinimum Winter Zone: §e" + minWinterZone +
                                        "\n§aMaximum Winter Zone: §e" + maxWinterZone +
                                        "\n§aMinimum Winter Hardiness for Sapling: §e" + minSaplingWinterHardiness +
                                        "\n§aMinimum Downfall: §e" + minDownfall +
                                        "\n§aMaximum Downfall: §e" + maxDownfall +
                                        "\n§aMinimum Summer Temperature: §e" + minSummerTemperature +
                                        "\n§aMaximum Summer Temperature: §e" + maxSummerTemperature +
                                        "\n§aMaximum Summer Heat for Sapling: §e" + maxSaplingSummerHeat +
                                        "\n§aUnsuitable Biome Rain Type: §e" + unsuitableBaseRainType +
                                        "\n§aUnsuitable Biome Drought Patterns: §e" + unsuitableDroughtPatterns),
                                player.getUniqueID()
                        );

                        world.playSound(null, player.getPosition(),
                                SoundEvents.BLOCK_NOTE_BLOCK_PLING,
                                SoundCategory.PLAYERS, 1.0F, 1.5F);
                    }


                }
            }
        }
        return ActionResult.resultSuccess(stack);
    }
}

