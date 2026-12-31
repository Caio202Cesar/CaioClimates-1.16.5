package com.caiocesarmods.caioclimates.block;

import com.caiocesarmods.caioclimates.CaioClimates;
import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.block.BurntBlocks.CharredBranches;
import com.caiocesarmods.caioclimates.block.BurntBlocks.CharredLog;
import com.caiocesarmods.caioclimates.block.Saplings.BambooTreeSapling;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.*;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateDecidous.TemperateDeciduousBranches;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateDecidous.TemperateDeciduousFallLeaves;
import com.caiocesarmods.caioclimates.item.ModItems;
import net.minecraft.block.*;
import net.minecraft.block.material.Material;
import net.minecraft.block.material.MaterialColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class ModBlocks {
    public static List<Block> blocksList = new ArrayList<>();

    public static final DeferredRegister<Block> BLOCKS
            = DeferredRegister.create(ForgeRegistries.BLOCKS, CaioClimates.MOD_ID);

    //Birch
    public static final RegistryObject<Block> BIRCH_FALL_LEAVES = registerBlock("birch_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    () -> Blocks.BIRCH_LEAVES,
                    ModBlocks.BIRCH_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 2,
                    SummerHeat.TUNDRA_COLD, SummerHeat.WARM, false, false));
    public static final RegistryObject<Block> BIRCH_BRANCHES = registerBlock("birch_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    () -> Blocks.BIRCH_LEAVES,
                    ModBlocks.BIRCH_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 2,
                    SummerHeat.TUNDRA_COLD, SummerHeat.WARM, false, false));

    //Oak
    public static final RegistryObject<Block> OAK_FALL_LEAVES = registerBlock("oak_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    () -> Blocks.OAK_LEAVES,
                    ModBlocks.OAK_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.COOLER, SummerHeat.SCORCHING, false, false));
    public static final RegistryObject<Block> OAK_BRANCHES = registerBlock("oak_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    () -> Blocks.OAK_LEAVES,
                    ModBlocks.OAK_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.COOLER, SummerHeat.SCORCHING, false, false));

    //Dark Oak
    public static final RegistryObject<Block> DARK_OAK_FALL_LEAVES = registerBlock("dark_oak_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    () -> Blocks.DARK_OAK_LEAVES,
                    ModBlocks.DARK_OAK_BRANCHES,
                    null,
                    ModItems.DARK_OAK_ACORN,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.COOLER, SummerHeat.SCORCHING,false,true));
    public static final RegistryObject<Block> DARK_OAK_BRANCHES = registerBlock("dark_oak_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES)
                    .hardnessAndResistance(0.2F).tickRandomly().notSolid().sound(SoundType.PLANT)
                    .harvestTool(ToolType.HOE),
                    () -> Blocks.DARK_OAK_LEAVES,
                    ModBlocks.DARK_OAK_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.COOLER, SummerHeat.SCORCHING, false, false));

    //Acacia
    public static final RegistryObject<Block> ACACIA_BRANCHES = registerBlock("acacia_branches",
            () -> new AcaciaBranches(AbstractBlock.Properties.create(Material.LEAVES)
                    .hardnessAndResistance(0.2F).tickRandomly().notSolid().sound(SoundType.PLANT)
                    .harvestTool(ToolType.HOE),
                    Blocks.ACACIA_LEAVES,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 9,
                    SummerHeat.MILD, SummerHeat.SCORCHING)); //Not replaced with TropicalSubtropicalDeciduousBranches!

    //Bamboo
    public static final RegistryObject<Block> BAMBOO_LEAVES = registerBlock("bamboo_leaves",
            () -> new EvergreenLeaves(AbstractBlock.Properties.create(Material.LEAVES)
                    .hardnessAndResistance(0.2F).tickRandomly().notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    ModBlocks.SCORCHED_WILLOW_LIKE_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 4,
                    SummerHeat.COOLER,
                    SummerHeat.SCORCHING));
    public static final RegistryObject<Block> BAMBOO_TREE_SAPLING = registerBlock("bamboo_tree_sapling",
            BambooTreeSapling::new);

    //Dead blocks
    public static final RegistryObject<Block> DEAD_BAMBOO_SHOOT = registerBlock("dead_bamboo_shoot",
            () -> new DeadBushBlock(AbstractBlock.Properties.create(Material.TALL_PLANTS, MaterialColor.WOOD)
                    .doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));

    public static final RegistryObject<Block> DEAD_BRANCHES = registerBlock("dead_branches",
            ModBlocks::createLeavesBlock);
    public static final RegistryObject<Block> DEAD_UPSIDE_DOWN_BRANCHES = registerBlock("dead_upside_down_branches",
            ModBlocks::createLeavesBlock);
    public static final RegistryObject<Block> DEAD_PLUMERIA_BRANCHES = registerBlock("dead_plumeria_branches",
            ModBlocks::createLeavesBlock);

    public static final RegistryObject<Block> CHARRED_LOG = registerBlock("charred_log",
            CharredLog::new);

    public static final RegistryObject<Block> CHARRED_BRANCHES = registerBlock("charred_branches",
            CharredBranches::new);
    public static final RegistryObject<Block> CHARRED_UPSIDE_DOWN_BRANCHES = registerBlock("charred_upside_down_branches",
            CharredBranches::new);
    public static final RegistryObject<Block> CHARRED_PLUMERIA_BRANCHES = registerBlock("charred_plumeria_branches",
            CharredBranches::new);

    public static final RegistryObject<Block> SCORCHED_LARGE_BROAD_LEAVES = registerBlock("scorched_large_broad_leaves",
            CharredBranches::new);
    public static final RegistryObject<Block> SCORCHED_SMALL_BROAD_LEAVES = registerBlock("scorched_small_broad_leaves",
            CharredBranches::new);
    public static final RegistryObject<Block> SCORCHED_SMALL_LEAVES = registerBlock("scorched_small_leaves",
            CharredBranches::new);
    public static final RegistryObject<Block> SCORCHED_JAPANESE_MAPLE_LEAVES = registerBlock("scorched_japanese_maple_leaves",
            CharredBranches::new);
    public static final RegistryObject<Block> SCORCHED_CONIFER_LEAVES = registerBlock("scorched_conifer_leaves",
            CharredBranches::new);
    public static final RegistryObject<Block> SCORCHED_LARGE_PALM_FROND = registerBlock("scorched_large_palm_frond",
            CharredBranches::new);
    public static final RegistryObject<Block> SCORCHED_SHORT_PALM_FROND = registerBlock("scorched_short_palm_frond",
            CharredBranches::new);
    public static final RegistryObject<Block> SCORCHED_MONKEY_PUZZLE_LEAVES = registerBlock("scorched_monkey_puzzle_leaves",
            CharredBranches::new);
    public static final RegistryObject<Block> SCORCHED_OLEANDER_LEAVES = registerBlock("scorched_oleander_leaves",
            CharredBranches::new);
    public static final RegistryObject<Block> SCORCHED_CANARY_DATE_FROND = registerBlock("scorched_canary_date_fronds",
            CharredBranches::new);
    public static final RegistryObject<Block> SCORCHED_CASHEW_LIKE_LEAVES = registerBlock("scorched_cashew_like_leaves",
            CharredBranches::new);
    public static final RegistryObject<Block> SCORCHED_TEAK_LEAVES = registerBlock("scorched_teak_leaves",
            CharredBranches::new);
    public static final RegistryObject<Block> SCORCHED_OITICICA_LEAVES = registerBlock("scorched_oiticica_leaves",
            CharredBranches::new);
    public static final RegistryObject<Block> SCORCHED_WILLOW_LEAVES = registerBlock("scorched_willow_leaves",
            CharredBranches::new);
    public static final RegistryObject<Block> SCORCHED_WILLOW_LIKE_LEAVES = registerBlock("scorched_willow_like_leaves",
            CharredBranches::new); //for leaves like yellow oleander's

    private static LeavesBlock createLeavesBlock() {
        return new LeavesBlock(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE));
    }

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties().group(ItemGroup.DECORATIONS)));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
