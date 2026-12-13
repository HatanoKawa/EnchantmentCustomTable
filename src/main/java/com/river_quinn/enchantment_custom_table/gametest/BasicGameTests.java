package com.river_quinn.enchantment_custom_table.gametest;

import io.netty.buffer.Unpooled;
import com.river_quinn.enchantment_custom_table.Config;
import com.river_quinn.enchantment_custom_table.EnchantmentCustomTable;
import com.river_quinn.enchantment_custom_table.block.entity.EnchantingCustomTableBlockEntity;
import com.river_quinn.enchantment_custom_table.block.entity.EnchantmentConversionTableBlockEntity;
import com.river_quinn.enchantment_custom_table.init.ModBlocks;
import com.river_quinn.enchantment_custom_table.utils.EnchantmentUtils;
import com.river_quinn.enchantment_custom_table.world.inventory.EnchantingCustomMenu;
import com.river_quinn.enchantment_custom_table.world.inventory.EnchantmentConversionMenu;
//? if >=1.21.5 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
//? if >=1.21.5 {
import net.minecraft.gametest.framework.FunctionGameTestInstance;
//?}
//? if <1.21.5 {
/*import net.minecraft.gametest.framework.GameTest;
*///?}
import net.minecraft.gametest.framework.GameTestHelper;
//? if >=1.21.5 {
import net.minecraft.gametest.framework.GameTestInstance;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
//?}
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
//? if >=1.21.5 {
import net.minecraft.network.chat.MutableComponent;
//?}
//? if >=1.21.11 {
import net.minecraft.resources.Identifier;
//?} else {
/*import net.minecraft.resources.ResourceLocation;*/
//?}
import net.minecraft.world.entity.player.Player;
//? if >=26.1 {
import net.minecraft.world.inventory.ContainerInput;
//?} else {
/*import net.minecraft.world.inventory.ClickType;*/
//?}
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
//? if >=1.21.5 {
import net.neoforged.bus.api.SubscribeEvent;
//?}
//? if >=1.21.5 {
import net.neoforged.fml.common.EventBusSubscriber;
//?} else {
/*import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
*///?}
import net.neoforged.neoforge.capabilities.Capabilities;
//? if >=1.21.5 {
import net.neoforged.neoforge.event.RegisterGameTestsEvent;
//?}
//? if <1.21.9 {
/*import net.neoforged.neoforge.items.IItemHandler;
*///?}
//? if >=1.21.9 {
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.ResourceHandlerUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;
//?}

import java.util.List;
//? if >=1.21.5 {
import java.util.function.Consumer;
//?}

import static com.river_quinn.enchantment_custom_table.gametest.GameTestAssertions.assertEnchantmentIdLevel;
import static com.river_quinn.enchantment_custom_table.gametest.GameTestAssertions.assertEnchantmentLevel;
import static com.river_quinn.enchantment_custom_table.gametest.GameTestAssertions.assertTrue;

//? if >=1.21.5 {
//? if >=1.21.6 {
@EventBusSubscriber(modid = EnchantmentCustomTable.MODID)
//?} else {
/*@EventBusSubscriber(modid = EnchantmentCustomTable.MODID, bus = EventBusSubscriber.Bus.MOD)
*///?}
//?} else {
/*@GameTestHolder(EnchantmentCustomTable.MODID)
@PrefixGameTestTemplate(false)
*///?}
public class BasicGameTests {
    private static final BlockPos ENCHANTING_CUSTOM_TABLE_POS = new BlockPos(1, 1, 1);
    private static final BlockPos ENCHANTMENT_CONVERSION_TABLE_POS = new BlockPos(3, 1, 1);
    //? if >=1.21.5 {
    //? if >=1.21.11 {
    private static final Identifier EMPTY_TEMPLATE =
            Identifier.fromNamespaceAndPath(EnchantmentCustomTable.MODID, "gametest/empty");
    //?} else {
    /*private static final ResourceLocation EMPTY_TEMPLATE =
            ResourceLocation.fromNamespaceAndPath(EnchantmentCustomTable.MODID, "gametest/empty");
    *///?}
    private static final List<TestRegistration> TESTS = List.of(
            new TestRegistration("functional_blocks_create_their_block_entities", 20, BasicGameTests::functionalBlocksCreateTheirBlockEntities),
            new TestRegistration("functional_menus_bind_to_placed_blocks", 40, BasicGameTests::functionalMenusBindToPlacedBlocks),
            new TestRegistration("conversion_table_consumes_configured_payment_and_clears_results_when_exhausted", 40, BasicGameTests::conversionTableConsumesConfiguredPaymentAndClearsResultsWhenExhausted),
            new TestRegistration("conversion_table_search_filters_results_by_client_matched_ids", 40, BasicGameTests::conversionTableSearchFiltersResultsByClientMatchedIds),
            new TestRegistration("conversion_table_can_be_limited_to_level_one_books", 40, BasicGameTests::conversionTableCanBeLimitedToLevelOneBooks),
            new TestRegistration("conversion_table_refills_taken_result_slot_after_pick", 40, BasicGameTests::conversionTableRefillsTakenResultSlotAfterPick),
            new TestRegistration("conversion_table_preserves_current_page_when_payment_input_changes", 40, BasicGameTests::conversionTablePreservesCurrentPageWhenPaymentInputChanges),
            new TestRegistration("conversion_table_preserves_search_filter_after_pick", 40, BasicGameTests::conversionTablePreservesSearchFilterAfterPick),
            new TestRegistration("conversion_table_copy_mode_generates_result_and_disables_candidates", 40, BasicGameTests::conversionTableCopyModeGeneratesResultAndDisablesCandidates),
            new TestRegistration("conversion_table_rejects_invalid_copy_templates", 40, BasicGameTests::conversionTableRejectsInvalidCopyTemplates),
            new TestRegistration("conversion_table_automation_inputs_materials_and_extracts_copies_only", 40, BasicGameTests::conversionTableAutomationInputsMaterialsAndExtractsCopiesOnly),
            new TestRegistration("conversion_table_free_cost_mode_uses_no_material_inputs", 40, BasicGameTests::conversionTableFreeCostModeUsesNoMaterialInputs),
            new TestRegistration("custom_table_splits_single_high_level_book_by_design", 40, BasicGameTests::customTableSplitsSingleHighLevelBookByDesign),
            new TestRegistration("custom_table_merges_duplicate_book_levels_without_vanilla_cap", 40, BasicGameTests::customTableMergesDuplicateBookLevelsWithoutVanillaCap),
            new TestRegistration("custom_table_rejects_overcap_merge_when_level_limit_is_enforced", 40, BasicGameTests::customTableRejectsOvercapMergeWhenLevelLimitIsEnforced),
            new TestRegistration("custom_table_level_limit_allows_new_overcap_enchantments", 40, BasicGameTests::customTableLevelLimitAllowsNewOvercapEnchantments),
            new TestRegistration("custom_table_incremental_merge_adds_one_for_same_level", 40, BasicGameTests::customTableIncrementalMergeAddsOneForSameLevel),
            new TestRegistration("custom_table_incremental_merge_rejects_different_level", 40, BasicGameTests::customTableIncrementalMergeRejectsDifferentLevel),
            new TestRegistration("custom_table_incremental_merge_obeys_vanilla_cap_when_level_limit_is_enforced", 40, BasicGameTests::customTableIncrementalMergeObeysVanillaCapWhenLevelLimitIsEnforced),
            new TestRegistration("custom_table_incremental_merge_allows_new_enchantments", 40, BasicGameTests::customTableIncrementalMergeAllowsNewEnchantments),
            new TestRegistration("custom_table_rejects_whole_multi_enchantment_book_when_one_entry_is_invalid", 40, BasicGameTests::customTableRejectsWholeMultiEnchantmentBookWhenOneEntryIsInvalid),
            new TestRegistration("custom_table_incremental_mode_splits_single_book_into_minus_one_pair", 40, BasicGameTests::customTableIncrementalModeSplitsSingleBookIntoMinusOnePair),
            new TestRegistration("custom_table_incremental_mode_taking_split_book_only_drops_source_book_one_level", 40, BasicGameTests::customTableIncrementalModeTakingSplitBookOnlyDropsSourceBookOneLevel),
            new TestRegistration("custom_table_quick_move_book_into_input_updates_tool", 40, BasicGameTests::customTableQuickMoveBookIntoInputUpdatesTool),
            new TestRegistration("custom_table_drag_insert_book_into_generated_slot_updates_tool", 40, BasicGameTests::customTableDragInsertBookIntoGeneratedSlotUpdatesTool),
            new TestRegistration("custom_table_keeps_tool_in_block_storage_after_menu_close", 40, BasicGameTests::customTableKeepsToolInBlockStorageAfterMenuClose),
            new TestRegistration("custom_table_automation_applies_accepted_book", 40, BasicGameTests::customTableAutomationAppliesAcceptedBook),
            new TestRegistration("custom_table_automation_rejects_invalid_book", 40, BasicGameTests::customTableAutomationRejectsInvalidBook),
            new TestRegistration("custom_table_removing_generated_book_subtracts_from_tool", 40, BasicGameTests::customTableRemovingGeneratedBookSubtractsFromTool),
            new TestRegistration("custom_table_empty_generated_slot_click_does_not_restore_stale_book", 40, BasicGameTests::customTableEmptyGeneratedSlotClickDoesNotRestoreStaleBook),
            new TestRegistration("custom_table_generated_slot_holes_survive_broadcast_after_removal", 40, BasicGameTests::customTableGeneratedSlotHolesSurviveBroadcastAfterRemoval),
            new TestRegistration("custom_table_generated_slot_click_preserves_visible_holes_with_stale_cache", 40, BasicGameTests::customTableGeneratedSlotClickPreservesVisibleHolesWithStaleCache),
            new TestRegistration("custom_table_generated_slot_quick_move_preserves_visible_holes_with_stale_cache", 40, BasicGameTests::customTableGeneratedSlotQuickMovePreservesVisibleHolesWithStaleCache),
            new TestRegistration("custom_table_quick_move_generated_book_subtracts_from_tool", 40, BasicGameTests::customTableQuickMoveGeneratedBookSubtractsFromTool),
            new TestRegistration("custom_table_export_all_enchantments_marks_stored_tool_changed", 40, BasicGameTests::customTableExportAllEnchantmentsMarksStoredToolChanged)
    );

    @SubscribeEvent
    public static void registerTests(RegisterGameTestsEvent event) {
        if (!isGameTestServerLaunch()) {
            return;
        }

        //? if >=26.1 {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath(EnchantmentCustomTable.MODID, "default")
        );
        //?} else if >=1.21.11 {
        /*Holder<TestEnvironmentDefinition> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath(EnchantmentCustomTable.MODID, "default")
        );
        *///?} else {
        /*Holder<TestEnvironmentDefinition> environment = event.registerEnvironment(
                ResourceLocation.fromNamespaceAndPath(EnchantmentCustomTable.MODID, "default")
        );
        *///?}

        for (TestRegistration test : TESTS) {
            registerTest(event, environment, test);
        }
    }

    private static void registerTest(
            RegisterGameTestsEvent event,
            //? if >=26.1 {
            Holder<TestEnvironmentDefinition<?>> environment,
            //?} else {
            /*Holder<TestEnvironmentDefinition> environment,
            *///?}
            TestRegistration test
    ) {
        event.registerTest(
                testId(test.name()),
                new DirectGameTestInstance(
                        new TestData<>(environment, EMPTY_TEMPLATE, test.timeoutTicks(), 0, true),
                        test.function()
                )
        );
    }

    private static boolean isGameTestServerLaunch() {
        Boolean serverModLoaderResult = invokeBoolean(
                "net.neoforged.neoforge.server.loading.ServerModLoader",
                "isGameTestServer"
        );
        if (serverModLoaderResult != null) {
            return serverModLoaderResult;
        }

        return Boolean.TRUE.equals(invokeBoolean(
                "net.neoforged.neoforge.gametest.GameTestHooks",
                "isGametestServer"
        ));
    }

    private static Boolean invokeBoolean(String className, String methodName) {
        try {
            Object result = Class.forName(className, false, BasicGameTests.class.getClassLoader())
                    .getMethod(methodName)
                    .invoke(null);
            return result instanceof Boolean value ? value : null;
        } catch (ReflectiveOperationException | LinkageError ignored) {
            return null;
        }
    }

    //? if >=1.21.11 {
    private static Identifier testId(String name) {
        return Identifier.fromNamespaceAndPath(EnchantmentCustomTable.MODID, name);
    }
    //?} else {
    /*private static ResourceLocation testId(String name) {
        return ResourceLocation.fromNamespaceAndPath(EnchantmentCustomTable.MODID, name);
    }
    *///?}

    private record TestRegistration(String name, int timeoutTicks, Consumer<GameTestHelper> function) {
    }

    private static final class DirectGameTestInstance extends GameTestInstance {
        private final Consumer<GameTestHelper> function;

        //? if >=26.1 {
        private DirectGameTestInstance(TestData<Holder<TestEnvironmentDefinition<?>>> testData, Consumer<GameTestHelper> function) {
        //?} else {
        /*private DirectGameTestInstance(TestData<Holder<TestEnvironmentDefinition>> testData, Consumer<GameTestHelper> function) {
        *///?}
            super(testData);
            this.function = function;
        }

        @Override
        public void run(GameTestHelper helper) {
            function.accept(helper);
        }

        @Override
        public MapCodec<? extends GameTestInstance> codec() {
            return FunctionGameTestInstance.CODEC;
        }

        @Override
        protected MutableComponent typeDescription() {
            return Component.literal("direct");
        }
    }
    //?}

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 20)
    *///?}
    public static void functionalBlocksCreateTheirBlockEntities(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());
        helper.setBlock(ENCHANTMENT_CONVERSION_TABLE_POS, ModBlocks.ENCHANTMENT_CONVERSION_TABLE_BLOCK.get());

        helper.assertBlockPresent(ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get(), ENCHANTING_CUSTOM_TABLE_POS);
        assertTrue(helper,
                blockEntity(helper, ENCHANTING_CUSTOM_TABLE_POS, EnchantingCustomTableBlockEntity.class) != null,
                "Enchanting Custom Table should create its block entity"
        );

        helper.assertBlockPresent(ModBlocks.ENCHANTMENT_CONVERSION_TABLE_BLOCK.get(), ENCHANTMENT_CONVERSION_TABLE_POS);
        assertTrue(helper,
                blockEntity(helper, ENCHANTMENT_CONVERSION_TABLE_POS, EnchantmentConversionTableBlockEntity.class) != null,
                "Enchantment Conversion Table should create its block entity"
        );

        helper.succeed();
    }
    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void functionalMenusBindToPlacedBlocks(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());
        helper.setBlock(ENCHANTMENT_CONVERSION_TABLE_POS, ModBlocks.ENCHANTMENT_CONVERSION_TABLE_BLOCK.get());

        Player player = helper.makeMockPlayer(GameType.CREATIVE);
        BlockPos enchantingCustomTablePos = helper.absolutePos(ENCHANTING_CUSTOM_TABLE_POS);
        BlockPos enchantmentConversionTablePos = helper.absolutePos(ENCHANTMENT_CONVERSION_TABLE_POS);

        movePlayerTo(player, enchantingCustomTablePos);
        EnchantingCustomMenu enchantingCustomMenu = new EnchantingCustomMenu(
                1,
                player.getInventory(),
                menuData(enchantingCustomTablePos)
        );
        assertTrue(helper,
                enchantingCustomMenu.boundBlockEntity instanceof EnchantingCustomTableBlockEntity,
                "Enchanting Custom Table menu should bind to its block entity"
        );
        assertTrue(helper,
                enchantingCustomMenu.stillValid(player),
                "Enchanting Custom Table menu should be valid near its block"
        );

        movePlayerTo(player, enchantmentConversionTablePos);
        EnchantmentConversionMenu enchantmentConversionMenu = new EnchantmentConversionMenu(
                2,
                player.getInventory(),
                menuData(enchantmentConversionTablePos)
        );
        assertTrue(helper,
                enchantmentConversionMenu.boundBlockEntity instanceof EnchantmentConversionTableBlockEntity,
                "Enchantment Conversion Table menu should bind to its block entity"
        );
        assertTrue(helper,
                enchantmentConversionMenu.stillValid(player),
                "Enchantment Conversion Table menu should be valid near its block"
        );

        helper.succeed();
    }
    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void conversionTableConsumesConfiguredPaymentAndClearsResultsWhenExhausted(GameTestHelper helper) {
        helper.setBlock(ENCHANTMENT_CONVERSION_TABLE_POS, ModBlocks.ENCHANTMENT_CONVERSION_TABLE_BLOCK.get());

        int originalEmeraldCost = Config.minimumEmeraldCost;
        int originalEmeraldBlockCost = Config.minimumEmeraldBlockCost;
        boolean originalConvertOnlyLevelOneBook = Config.convertOnlyLevelOneBook;
        Config.minimumEmeraldCost = 3;
        Config.minimumEmeraldBlockCost = 0;
        Config.convertOnlyLevelOneBook = false;

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantmentConversionMenu menu = conversionMenu(helper, player);

            menu.getSlot(0).setByPlayer(new ItemStack(Items.BOOK));
            menu.getSlot(1).setByPlayer(new ItemStack(Items.EMERALD, 3));

            assertTrue(helper, menu.totalPage > 0, "Conversion table should generate at least one page when funded");
            assertTrue(helper,
                    menu.getSlot(2).getItem().is(Items.ENCHANTED_BOOK),
                    "Conversion table should generate selectable enchanted books"
            );
            assertTrue(helper, menu.pickEnchantedBook(), "Picking a generated book should consume configured resources");
            assertTrue(helper, menu.getSlot(0).getItem().isEmpty(), "One normal book should be consumed");
            assertTrue(helper, menu.getSlot(1).getItem().isEmpty(), "Configured emerald payment should be consumed");
            assertTrue(helper, menu.totalPage == 0, "Generated results should clear when resources are exhausted");
            assertTrue(helper, menu.getSlot(2).getItem().isEmpty(), "Generated result slots should be empty after resources run out");

            helper.succeed();
        } finally {
            Config.minimumEmeraldCost = originalEmeraldCost;
            Config.minimumEmeraldBlockCost = originalEmeraldBlockCost;
            Config.convertOnlyLevelOneBook = originalConvertOnlyLevelOneBook;
        }
    }
    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void conversionTableSearchFiltersResultsByClientMatchedIds(GameTestHelper helper) {
        helper.setBlock(ENCHANTMENT_CONVERSION_TABLE_POS, ModBlocks.ENCHANTMENT_CONVERSION_TABLE_BLOCK.get());

        int originalEmeraldCost = Config.minimumEmeraldCost;
        int originalEmeraldBlockCost = Config.minimumEmeraldBlockCost;
        boolean originalConvertOnlyLevelOneBook = Config.convertOnlyLevelOneBook;
        Config.minimumEmeraldCost = 1;
        Config.minimumEmeraldBlockCost = 0;
        Config.convertOnlyLevelOneBook = false;

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantmentConversionMenu menu = conversionMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
            var sharpnessId = enchantmentId(helper, sharpness);

            menu.getSlot(0).setByPlayer(new ItemStack(Items.BOOK, 2));
            menu.getSlot(1).setByPlayer(new ItemStack(Items.EMERALD, 2));

            menu.setSearchQuery("localized-sharpness", "zh_cn", List.of(sharpnessId));

            assertTrue(helper, menu.totalPage == 1, "Client matched ids should narrow the conversion list to one page");
            assertEnchantmentIdLevel(
                    helper,
                    menu.getSlot(2).getItem(),
                    sharpnessId,
                    sharpness.value().getMaxLevel(),
                    "Filtered conversion result should be the client-matched enchantment"
            );
            assertTrue(helper, menu.getSlot(3).getItem().isEmpty(), "Only the matched enchantment should be shown");

            menu.setSearchQuery("definitely-missing-enchantment", "en_us", List.of());

            assertTrue(helper, menu.totalPage == 0, "No-match search should clear conversion pages");
            assertTrue(helper, menu.getSlot(2).getItem().isEmpty(), "No-match search should clear visible result slots");

            helper.succeed();
        } finally {
            Config.minimumEmeraldCost = originalEmeraldCost;
            Config.minimumEmeraldBlockCost = originalEmeraldBlockCost;
            Config.convertOnlyLevelOneBook = originalConvertOnlyLevelOneBook;
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void conversionTableCanBeLimitedToLevelOneBooks(GameTestHelper helper) {
        helper.setBlock(ENCHANTMENT_CONVERSION_TABLE_POS, ModBlocks.ENCHANTMENT_CONVERSION_TABLE_BLOCK.get());

        int originalEmeraldCost = Config.minimumEmeraldCost;
        int originalEmeraldBlockCost = Config.minimumEmeraldBlockCost;
        boolean originalConvertOnlyLevelOneBook = Config.convertOnlyLevelOneBook;
        Config.minimumEmeraldCost = 1;
        Config.minimumEmeraldBlockCost = 0;
        Config.convertOnlyLevelOneBook = true;

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantmentConversionMenu menu = conversionMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
            var sharpnessId = enchantmentId(helper, sharpness);

            menu.getSlot(0).setByPlayer(new ItemStack(Items.BOOK));
            menu.getSlot(1).setByPlayer(new ItemStack(Items.EMERALD));
            menu.setSearchQuery("localized-sharpness", "zh_cn", List.of(sharpnessId));

            assertEnchantmentIdLevel(
                    helper,
                    menu.getSlot(2).getItem(),
                    sharpnessId,
                    1,
                    "Level-one conversion mode should generate level-one enchanted books"
            );

            helper.succeed();
        } finally {
            Config.minimumEmeraldCost = originalEmeraldCost;
            Config.minimumEmeraldBlockCost = originalEmeraldBlockCost;
            Config.convertOnlyLevelOneBook = originalConvertOnlyLevelOneBook;
        }
    }
    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void conversionTableRefillsTakenResultSlotAfterPick(GameTestHelper helper) {
        helper.setBlock(ENCHANTMENT_CONVERSION_TABLE_POS, ModBlocks.ENCHANTMENT_CONVERSION_TABLE_BLOCK.get());

        int originalEmeraldCost = Config.minimumEmeraldCost;
        int originalEmeraldBlockCost = Config.minimumEmeraldBlockCost;
        boolean originalConvertOnlyLevelOneBook = Config.convertOnlyLevelOneBook;
        Config.minimumEmeraldCost = 0;
        Config.minimumEmeraldBlockCost = 1;
        Config.convertOnlyLevelOneBook = false;

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantmentConversionMenu menu = conversionMenu(helper, player);

            menu.getSlot(0).setByPlayer(new ItemStack(Items.BOOK, 64));
            menu.getSlot(1).setByPlayer(new ItemStack(Items.EMERALD_BLOCK, 64));

            assertTrue(helper, menu.totalPage > 0, "Funded conversion table should generate result pages");
            assertTrue(helper, menu.getSlot(2).getItem().is(Items.ENCHANTED_BOOK), "First result slot should start filled");
            assertTrue(helper, menu.getSlot(3).getItem().is(Items.ENCHANTED_BOOK), "Second result slot should start filled");

            player.containerMenu = menu;
            //? if >=26.1 {
            menu.clicked(2, 0, ContainerInput.PICKUP, player);
            //?} else {
            /*menu.clicked(2, 0, ClickType.PICKUP, player);
            *///?}
            ItemStack taken = menu.getCarried();

            assertTrue(helper, taken.is(Items.ENCHANTED_BOOK), "Taking a result slot should return an enchanted book");
            assertTrue(helper, menu.getSlot(0).getItem().getCount() == 63, "Taking a result should consume one normal book");
            assertTrue(helper, menu.getSlot(1).getItem().getCount() == 63, "Taking a result should consume one emerald block");
            assertTrue(helper, menu.getSlot(2).getItem().is(Items.ENCHANTED_BOOK), "Taken result slot should be refilled immediately");
            assertTrue(helper, menu.getSlot(3).getItem().is(Items.ENCHANTED_BOOK), "Other visible result slots should remain filled");

            helper.succeed();
        } finally {
            Config.minimumEmeraldCost = originalEmeraldCost;
            Config.minimumEmeraldBlockCost = originalEmeraldBlockCost;
            Config.convertOnlyLevelOneBook = originalConvertOnlyLevelOneBook;
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void conversionTablePreservesCurrentPageWhenPaymentInputChanges(GameTestHelper helper) {
        helper.setBlock(ENCHANTMENT_CONVERSION_TABLE_POS, ModBlocks.ENCHANTMENT_CONVERSION_TABLE_BLOCK.get());

        int originalEmeraldCost = Config.minimumEmeraldCost;
        int originalEmeraldBlockCost = Config.minimumEmeraldBlockCost;
        boolean originalConvertOnlyLevelOneBook = Config.convertOnlyLevelOneBook;
        Config.minimumEmeraldCost = 0;
        Config.minimumEmeraldBlockCost = 1;
        Config.convertOnlyLevelOneBook = false;

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantmentConversionMenu menu = conversionMenu(helper, player);

            menu.getSlot(0).setByPlayer(new ItemStack(Items.BOOK, 64));
            menu.getSlot(1).setByPlayer(new ItemStack(Items.EMERALD_BLOCK, 2));

            assertTrue(helper, menu.totalPage > 1, "Conversion table should have multiple pages for page preservation coverage");
            menu.turnPage(1);
            ItemStack pageTwoFirstSlot = menu.getSlot(EnchantmentConversionMenu.ENCHANTED_BOOK_SLOT_START).getItem().copy();
            int totalPageBeforeInput = menu.totalPage;

            menu.boundBlockEntity.getInventory().setStackInSlot(
                    EnchantmentConversionTableBlockEntity.PAYMENT_SLOT,
                    new ItemStack(Items.EMERALD_BLOCK, 3)
            );
            menu.broadcastChanges();

            assertTrue(helper, menu.currentPage == 1, "External payment input should preserve the current result page");
            assertTrue(helper, menu.totalPage == totalPageBeforeInput, "External payment input should preserve the page count");
            assertTrue(helper,
                    ItemStack.isSameItemSameComponents(
                            pageTwoFirstSlot,
                            menu.getSlot(EnchantmentConversionMenu.ENCHANTED_BOOK_SLOT_START).getItem()
                    ),
                    "External payment input should not replace visible page-two results with page-one results"
            );

            helper.succeed();
        } finally {
            Config.minimumEmeraldCost = originalEmeraldCost;
            Config.minimumEmeraldBlockCost = originalEmeraldBlockCost;
            Config.convertOnlyLevelOneBook = originalConvertOnlyLevelOneBook;
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void conversionTablePreservesSearchFilterAfterPick(GameTestHelper helper) {
        helper.setBlock(ENCHANTMENT_CONVERSION_TABLE_POS, ModBlocks.ENCHANTMENT_CONVERSION_TABLE_BLOCK.get());

        int originalEmeraldCost = Config.minimumEmeraldCost;
        int originalEmeraldBlockCost = Config.minimumEmeraldBlockCost;
        boolean originalConvertOnlyLevelOneBook = Config.convertOnlyLevelOneBook;
        Config.minimumEmeraldCost = 0;
        Config.minimumEmeraldBlockCost = 1;
        Config.convertOnlyLevelOneBook = false;

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantmentConversionMenu menu = conversionMenu(helper, player);
            Holder<Enchantment> depthStrider = enchantment(helper, Enchantments.DEPTH_STRIDER);
            var depthStriderId = enchantmentId(helper, depthStrider);

            menu.getSlot(0).setByPlayer(new ItemStack(Items.BOOK, 64));
            menu.getSlot(1).setByPlayer(new ItemStack(Items.EMERALD_BLOCK, 64));
            menu.setSearchQuery("深海", "zh_cn", List.of(depthStriderId));

            assertTrue(helper, menu.totalPage == 1, "Single search match should keep one conversion page");
            assertEnchantmentIdLevel(
                    helper,
                    menu.getSlot(2).getItem(),
                    depthStriderId,
                    depthStrider.value().getMaxLevel(),
                    "Filtered conversion result should start as the client-matched enchantment"
            );
            assertTrue(helper, menu.getSlot(3).getItem().isEmpty(), "Search-filtered conversion results should not show unrelated enchantments");

            player.containerMenu = menu;
            //? if >=26.1 {
            menu.clicked(2, 0, ContainerInput.PICKUP, player);
            //?} else {
            /*menu.clicked(2, 0, ClickType.PICKUP, player);
            *///?}
            ItemStack taken = menu.getCarried();

            assertTrue(helper, taken.is(Items.ENCHANTED_BOOK), "Taking a filtered result should return an enchanted book");
            assertTrue(helper, menu.getSlot(0).getItem().getCount() == 63, "Taking a filtered result should consume one normal book");
            assertTrue(helper, menu.getSlot(1).getItem().getCount() == 63, "Taking a filtered result should consume one emerald block");
            assertTrue(helper, menu.totalPage == 1, "Taking a filtered result should preserve the search page count");
            assertEnchantmentIdLevel(
                    helper,
                    menu.getSlot(2).getItem(),
                    depthStriderId,
                    depthStrider.value().getMaxLevel(),
                    "Taking a filtered result should refill with the same filtered enchantment"
            );
            assertTrue(helper, menu.getSlot(3).getItem().isEmpty(), "Taking a filtered result should not repopulate unrelated enchantments");

            helper.succeed();
        } finally {
            Config.minimumEmeraldCost = originalEmeraldCost;
            Config.minimumEmeraldBlockCost = originalEmeraldBlockCost;
            Config.convertOnlyLevelOneBook = originalConvertOnlyLevelOneBook;
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void conversionTableCopyModeGeneratesResultAndDisablesCandidates(GameTestHelper helper) {
        helper.setBlock(ENCHANTMENT_CONVERSION_TABLE_POS, ModBlocks.ENCHANTMENT_CONVERSION_TABLE_BLOCK.get());

        int originalEmeraldCost = Config.minimumEmeraldCost;
        int originalEmeraldBlockCost = Config.minimumEmeraldBlockCost;
        Config.minimumEmeraldCost = 1;
        Config.minimumEmeraldBlockCost = 0;

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantmentConversionMenu menu = conversionMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);

            menu.getSlot(0).setByPlayer(new ItemStack(Items.BOOK, 2));
            menu.getSlot(1).setByPlayer(new ItemStack(Items.EMERALD, 2));
            menu.getSlot(EnchantmentConversionMenu.TEMPLATE_BOOK_SLOT).setByPlayer(enchantedBook(sharpness, 3));

            assertTrue(helper, menu.totalPage == 0, "Copy mode should disable normal conversion pages");
            assertTrue(helper, menu.getSlot(2).getItem().isEmpty(), "Copy mode should clear selectable candidate slots");
            assertTrue(helper, menu.getSlot(0).getItem().getCount() == 1, "Copy mode should consume one normal book for the first copy");
            assertTrue(helper, menu.getSlot(1).getItem().getCount() == 1, "Copy mode should consume one emerald for the first copy");
            assertEnchantmentLevel(
                    helper,
                    menu.getSlot(EnchantmentConversionMenu.COPY_RESULT_SLOT).getItem(),
                    sharpness,
                    3,
                    "Copy result should match the template book"
            );

            menu.getSlot(EnchantmentConversionMenu.COPY_RESULT_SLOT).remove(1);
            menu.getSlot(EnchantmentConversionMenu.COPY_RESULT_SLOT).onTake(player, ItemStack.EMPTY);

            assertEnchantmentLevel(
                    helper,
                    menu.getSlot(EnchantmentConversionMenu.COPY_RESULT_SLOT).getItem(),
                    sharpness,
                    3,
                    "Taking a copy should generate the next copy while materials remain"
            );
            assertTrue(helper, menu.getSlot(0).getItem().isEmpty(), "Second copy should consume the final normal book");
            assertTrue(helper, menu.getSlot(1).getItem().isEmpty(), "Second copy should consume the final emerald");

            helper.succeed();
        } finally {
            Config.minimumEmeraldCost = originalEmeraldCost;
            Config.minimumEmeraldBlockCost = originalEmeraldBlockCost;
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void conversionTableRejectsInvalidCopyTemplates(GameTestHelper helper) {
        helper.setBlock(ENCHANTMENT_CONVERSION_TABLE_POS, ModBlocks.ENCHANTMENT_CONVERSION_TABLE_BLOCK.get());

        Player player = helper.makeMockPlayer(GameType.CREATIVE);
        EnchantmentConversionMenu menu = conversionMenu(helper, player);
        Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
        Holder<Enchantment> unbreaking = enchantment(helper, Enchantments.UNBREAKING);

        ItemStack multiEnchantmentBook = enchantedBook(sharpness, 3);
        multiEnchantmentBook.enchant(unbreaking, 1);
        ItemStack overMaxBook = enchantedBook(sharpness, sharpness.value().getMaxLevel() + 1);

        assertTrue(helper,
                !menu.getSlot(EnchantmentConversionMenu.TEMPLATE_BOOK_SLOT).mayPlace(multiEnchantmentBook),
                "Copy template slot should reject multi-enchantment books"
        );
        assertTrue(helper,
                !menu.getSlot(EnchantmentConversionMenu.TEMPLATE_BOOK_SLOT).mayPlace(overMaxBook),
                "Copy template slot should reject books above the enchantment max level"
        );

        helper.succeed();
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void conversionTableAutomationInputsMaterialsAndExtractsCopiesOnly(GameTestHelper helper) {
        helper.setBlock(ENCHANTMENT_CONVERSION_TABLE_POS, ModBlocks.ENCHANTMENT_CONVERSION_TABLE_BLOCK.get());

        int originalEmeraldCost = Config.minimumEmeraldCost;
        int originalEmeraldBlockCost = Config.minimumEmeraldBlockCost;
        Config.minimumEmeraldCost = 1;
        Config.minimumEmeraldBlockCost = 0;

        try {
            EnchantmentConversionTableBlockEntity blockEntity = blockEntity(
                    helper,
                    ENCHANTMENT_CONVERSION_TABLE_POS,
                    EnchantmentConversionTableBlockEntity.class
            );
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
            blockEntity.getInventory().setStackInSlot(
                    EnchantmentConversionTableBlockEntity.TEMPLATE_SLOT,
                    enchantedBook(sharpness, 2)
            );
            //? if >=1.21.9 {
            ResourceHandler<ItemResource> handler = helper.getLevel().getCapability(
                    Capabilities.Item.BLOCK,
                    helper.absolutePos(ENCHANTMENT_CONVERSION_TABLE_POS),
                    Direction.UP
            );
            //?} else {
            /*IItemHandler handler = helper.getLevel().getCapability(
                    Capabilities.ItemHandler.BLOCK,
                    helper.absolutePos(ENCHANTMENT_CONVERSION_TABLE_POS),
                    Direction.UP
            );
            *///?}

            assertTrue(helper, handler != null, "Conversion table should expose an item handler capability");
            assertTrue(helper, insertStack(handler, 2, new ItemStack(Items.BOOK)).getCount() == 1, "Automation should not insert into the output slot");
            assertTrue(helper, extractStack(handler, 0, 1).isEmpty(), "Automation should not extract input books");

            assertTrue(helper, insertStack(handler, 0, new ItemStack(Items.BOOK, 2)).isEmpty(), "Automation should insert normal books");
            assertTrue(helper, insertStack(handler, 1, new ItemStack(Items.EMERALD, 2)).isEmpty(), "Automation should insert payment items");
            assertEnchantmentLevel(
                    helper,
                    stackInSlot(handler, 2),
                    sharpness,
                    2,
                    "Automation should expose the generated copy in its output slot"
            );
            //? if >=1.21.9 {
            assertTrue(helper, !ResourceHandlerUtil.isFull(handler), "Conversion automation should not look full while input slots can accept materials");
            assertTrue(helper, handler.getCapacityAsLong(0, ItemResource.EMPTY) > 0, "Book input should expose general capacity while copy output is full");
            assertTrue(helper, handler.getCapacityAsLong(1, ItemResource.EMPTY) > 0, "Payment input should expose general capacity while copy output is full");
            //?}
            assertTrue(helper, insertStack(handler, 0, new ItemStack(Items.BOOK)).isEmpty(), "Automation should keep accepting books while copy output is full");
            assertTrue(helper, insertStack(handler, 1, new ItemStack(Items.EMERALD)).isEmpty(), "Automation should keep accepting payment items while copy output is full");

            ItemStack firstCopy = extractStack(handler, 2, 1);
            assertEnchantmentLevel(helper, firstCopy, sharpness, 2, "Automation should extract the generated copy");
            assertEnchantmentLevel(
                    helper,
                    stackInSlot(handler, 2),
                    sharpness,
                    2,
                    "Extracting a copy should generate the next copy while materials remain"
            );

            helper.succeed();
        } finally {
            Config.minimumEmeraldCost = originalEmeraldCost;
            Config.minimumEmeraldBlockCost = originalEmeraldBlockCost;
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void conversionTableFreeCostModeUsesNoMaterialInputs(GameTestHelper helper) {
        helper.setBlock(ENCHANTMENT_CONVERSION_TABLE_POS, ModBlocks.ENCHANTMENT_CONVERSION_TABLE_BLOCK.get());

        boolean originalFreeConversionTableCosts = Config.freeConversionTableCosts;
        int originalEmeraldCost = Config.minimumEmeraldCost;
        int originalEmeraldBlockCost = Config.minimumEmeraldBlockCost;
        Config.freeConversionTableCosts = true;
        Config.minimumEmeraldCost = 36;
        Config.minimumEmeraldBlockCost = 4;

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantmentConversionMenu menu = conversionMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);

            assertTrue(helper, menu.totalPage > 0, "Free conversion mode should generate candidates without materials");
            assertTrue(helper, menu.getSlot(2).getItem().is(Items.ENCHANTED_BOOK), "Free conversion mode should show generated books");
            assertTrue(helper, !menu.getSlot(0).mayPlace(new ItemStack(Items.BOOK)), "Free conversion mode should reject book slot input");
            assertTrue(helper, !menu.getSlot(1).mayPlace(new ItemStack(Items.EMERALD)), "Free conversion mode should reject emerald slot input");
            assertTrue(helper, !menu.getSlot(1).mayPlace(new ItemStack(Items.EMERALD_BLOCK)), "Free conversion mode should reject emerald block slot input");

            menu.boundBlockEntity.getInventory().setStackInSlot(
                    EnchantmentConversionTableBlockEntity.BOOK_SLOT,
                    new ItemStack(Items.BOOK, 2)
            );
            menu.boundBlockEntity.getInventory().setStackInSlot(
                    EnchantmentConversionTableBlockEntity.PAYMENT_SLOT,
                    new ItemStack(Items.EMERALD, 2)
            );
            assertTrue(helper, menu.pickEnchantedBook(), "Free conversion mode should allow taking generated books");
            assertTrue(helper, menu.getSlot(0).getItem().getCount() == 2, "Free conversion mode should not consume stored normal books");
            assertTrue(helper, menu.getSlot(1).getItem().getCount() == 2, "Free conversion mode should not consume stored payment items");

            menu.boundBlockEntity.getInventory().setStackInSlot(EnchantmentConversionTableBlockEntity.BOOK_SLOT, ItemStack.EMPTY);
            menu.boundBlockEntity.getInventory().setStackInSlot(EnchantmentConversionTableBlockEntity.PAYMENT_SLOT, ItemStack.EMPTY);
            menu.getSlot(EnchantmentConversionMenu.TEMPLATE_BOOK_SLOT).setByPlayer(enchantedBook(sharpness, 2));
            assertEnchantmentLevel(
                    helper,
                    menu.getSlot(EnchantmentConversionMenu.COPY_RESULT_SLOT).getItem(),
                    sharpness,
                    2,
                    "Free conversion mode should generate copy results without materials"
            );

            //? if >=1.21.9 {
            ResourceHandler<ItemResource> handler = helper.getLevel().getCapability(
                    Capabilities.Item.BLOCK,
                    helper.absolutePos(ENCHANTMENT_CONVERSION_TABLE_POS),
                    Direction.UP
            );
            //?} else {
            /*IItemHandler handler = helper.getLevel().getCapability(
                    Capabilities.ItemHandler.BLOCK,
                    helper.absolutePos(ENCHANTMENT_CONVERSION_TABLE_POS),
                    Direction.UP
            );
            *///?}
            assertTrue(helper, handler != null, "Conversion table should expose automation in free mode");
            assertTrue(helper, insertStack(handler, 0, new ItemStack(Items.BOOK)).getCount() == 1, "Free conversion automation should reject book input");
            assertTrue(helper, insertStack(handler, 1, new ItemStack(Items.EMERALD)).getCount() == 1, "Free conversion automation should reject payment input");
            //? if >=1.21.9 {
            assertTrue(helper, handler.getCapacityAsLong(0, ItemResource.EMPTY) == 0, "Free conversion automation should expose no book input capacity");
            assertTrue(helper, handler.getCapacityAsLong(1, ItemResource.EMPTY) == 0, "Free conversion automation should expose no payment input capacity");
            //?}
            ItemStack copy = extractStack(handler, 2, 1);
            assertEnchantmentLevel(helper, copy, sharpness, 2, "Free conversion automation should still extract copy results");
            assertEnchantmentLevel(
                    helper,
                    stackInSlot(handler, 2),
                    sharpness,
                    2,
                    "Free conversion automation should regenerate copy output after extraction"
            );

            helper.succeed();
        } finally {
            Config.freeConversionTableCosts = originalFreeConversionTableCosts;
            Config.minimumEmeraldCost = originalEmeraldCost;
            Config.minimumEmeraldBlockCost = originalEmeraldBlockCost;
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableSplitsSingleHighLevelBookByDesign(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        ConfigSnapshot config = useMergeConfig(false, false);

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantingCustomMenu menu = enchantingMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);

            menu.getSlot(0).setByPlayer(enchantedBook(sharpness, 8));

            assertTrue(helper, menu.totalPage == 1, "High-level single-enchantment books should generate one result page");
            assertEnchantmentLevel(helper, menu.getSlot(2).getItem(), sharpness, 4, "First split book should contain half the source level");
            assertEnchantmentLevel(helper, menu.getSlot(3).getItem(), sharpness, 2, "Second split book should contain the next binary level");
            assertEnchantmentLevel(helper, menu.getSlot(4).getItem(), sharpness, 1, "Third split book should contain the final unique level");
            assertTrue(helper, menu.getSlot(5).getItem().isEmpty(), "No duplicate split book should be generated");

            player.containerMenu = menu;
            //? if >=26.1 {
            menu.clicked(2, 0, ContainerInput.QUICK_MOVE, player);
            //?} else {
            /*menu.clicked(2, 0, ClickType.QUICK_MOVE, player);
            *///?}
            assertTrue(helper, player.getInventory().contains(enchantedBook(sharpness, 4)), "Shift-click should take the chosen split book");
            assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), sharpness, 4, "One Shift-click should subtract only the selected level");
            assertEnchantmentLevel(helper, menu.getSlot(2).getItem(), sharpness, 2, "The refreshed split option should stay in the table");

            helper.succeed();
        } finally {
            config.restore();
        }
    }
    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableMergesDuplicateBookLevelsWithoutVanillaCap(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        ConfigSnapshot config = useMergeConfig(false, false);

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantingCustomMenu menu = enchantingMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
            ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
            sword.enchant(sharpness, 4);

            menu.getSlot(0).setByPlayer(sword);
            assertTrue(helper,
                    menu.addEnchantment(enchantedBook(sharpness, 4), 1, true),
                    "Default merge mode should allow direct over-cap merges"
            );

            assertEnchantmentLevel(
                    helper,
                    menu.getSlot(0).getItem(),
                    sharpness,
                    8,
                    "Custom table should add duplicate enchantment levels instead of enforcing vanilla max level"
            );

            helper.succeed();
        } finally {
            config.restore();
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableRejectsOvercapMergeWhenLevelLimitIsEnforced(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        ConfigSnapshot config = useMergeConfig(true, false);

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantingCustomMenu menu = enchantingMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
            ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
            sword.enchant(sharpness, 4);
            ItemStack book = enchantedBook(sharpness, 4);

            menu.getSlot(0).setByPlayer(sword);

            assertTrue(helper, !menu.getSlot(1).mayPlace(book), "Input slot should reject over-cap duplicate books when level limits are enforced");
            assertTrue(helper, !menu.addEnchantment(book, 1, true), "Core add path should reject over-cap duplicate books when level limits are enforced");
            assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), sharpness, 4, "Rejected merge should leave the tool unchanged");

            helper.succeed();
        } finally {
            config.restore();
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableLevelLimitAllowsNewOvercapEnchantments(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        ConfigSnapshot config = useMergeConfig(true, false);

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantingCustomMenu menu = enchantingMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
            Holder<Enchantment> unbreaking = enchantment(helper, Enchantments.UNBREAKING);
            ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
            sword.enchant(sharpness, 5);
            ItemStack overcapNewBook = enchantedBook(unbreaking, unbreaking.value().getMaxLevel() + 2);

            menu.getSlot(0).setByPlayer(sword);

            assertTrue(helper, menu.getSlot(1).mayPlace(overcapNewBook), "Level limits should not reject new over-cap enchantments");
            assertTrue(helper, menu.addEnchantment(overcapNewBook, 1, true), "Core add path should allow new over-cap enchantments");
            assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), sharpness, 5, "Existing enchantment should remain unchanged");
            assertEnchantmentLevel(
                    helper,
                    menu.getSlot(0).getItem(),
                    unbreaking,
                    unbreaking.value().getMaxLevel() + 2,
                    "New over-cap enchantment should be added even when merge limits are enforced"
            );

            helper.succeed();
        } finally {
            config.restore();
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableIncrementalMergeAddsOneForSameLevel(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        ConfigSnapshot config = useMergeConfig(false, true);

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantingCustomMenu menu = enchantingMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
            ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
            sword.enchant(sharpness, 5);

            menu.getSlot(0).setByPlayer(sword);

            assertTrue(helper, menu.addEnchantment(enchantedBook(sharpness, 5), 1, true), "Incremental merge should accept same-level duplicate books");
            assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), sharpness, 6, "Incremental merge should add one level");

            helper.succeed();
        } finally {
            config.restore();
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableIncrementalMergeRejectsDifferentLevel(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        ConfigSnapshot config = useMergeConfig(false, true);

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantingCustomMenu menu = enchantingMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
            ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
            sword.enchant(sharpness, 5);
            ItemStack book = enchantedBook(sharpness, 4);

            menu.getSlot(0).setByPlayer(sword);

            assertTrue(helper, !menu.getSlot(1).mayPlace(book), "Input slot should reject different-level duplicate books in incremental mode");
            assertTrue(helper, !menu.addEnchantment(book, 1, true), "Core add path should reject different-level duplicate books in incremental mode");
            assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), sharpness, 5, "Rejected incremental merge should leave the tool unchanged");

            helper.succeed();
        } finally {
            config.restore();
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableIncrementalMergeObeysVanillaCapWhenLevelLimitIsEnforced(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        ConfigSnapshot config = useMergeConfig(true, true);

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantingCustomMenu menu = enchantingMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
            ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
            sword.enchant(sharpness, 5);
            ItemStack book = enchantedBook(sharpness, 5);

            menu.getSlot(0).setByPlayer(sword);

            assertTrue(helper, !menu.getSlot(1).mayPlace(book), "Input slot should reject incremental merges above the vanilla cap when limits are enforced");
            assertTrue(helper, !menu.addEnchantment(book, 1, true), "Core add path should reject incremental merges above the vanilla cap when limits are enforced");
            assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), sharpness, 5, "Rejected over-cap incremental merge should leave the tool unchanged");

            helper.succeed();
        } finally {
            config.restore();
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableIncrementalMergeAllowsNewEnchantments(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        ConfigSnapshot config = useMergeConfig(true, true);

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantingCustomMenu menu = enchantingMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
            Holder<Enchantment> unbreaking = enchantment(helper, Enchantments.UNBREAKING);
            ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
            sword.enchant(sharpness, 5);

            menu.getSlot(0).setByPlayer(sword);

            assertTrue(helper, menu.addEnchantment(enchantedBook(unbreaking, 3), 1, true), "Incremental mode should not block new enchantments");
            assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), sharpness, 5, "Existing enchantment should remain unchanged");
            assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), unbreaking, 3, "New enchantment should be added normally");

            helper.succeed();
        } finally {
            config.restore();
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableRejectsWholeMultiEnchantmentBookWhenOneEntryIsInvalid(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        ConfigSnapshot config = useMergeConfig(false, true);

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantingCustomMenu menu = enchantingMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
            Holder<Enchantment> unbreaking = enchantment(helper, Enchantments.UNBREAKING);
            ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
            sword.enchant(sharpness, 5);
            ItemStack book = enchantedBook(sharpness, 4);
            book.enchant(unbreaking, 3);

            menu.getSlot(0).setByPlayer(sword);

            assertTrue(helper, !menu.addEnchantment(book, 1, true), "A multi-enchantment book should be rejected atomically if any entry is invalid");
            assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), sharpness, 5, "Invalid multi-book should not change existing enchantments");
            assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), unbreaking, 0, "Invalid multi-book should not add otherwise valid new enchantments");

            helper.succeed();
        } finally {
            config.restore();
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableIncrementalModeSplitsSingleBookIntoMinusOnePair(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        ConfigSnapshot config = useMergeConfig(false, true);

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantingCustomMenu menu = enchantingMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);

            menu.getSlot(0).setByPlayer(enchantedBook(sharpness, 8));

            assertTrue(helper, menu.totalPage == 1, "High-level single-enchantment books should generate one result page");
            assertEnchantmentLevel(helper, menu.getSlot(2).getItem(), sharpness, 7, "First incremental split book should be one level lower");
            assertEnchantmentLevel(helper, menu.getSlot(3).getItem(), sharpness, 7, "Second incremental split book should be one level lower");
            assertTrue(helper, menu.getSlot(4).getItem().isEmpty(), "Incremental split should only generate the matching pair");

            helper.succeed();
        } finally {
            config.restore();
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableIncrementalModeTakingSplitBookOnlyDropsSourceBookOneLevel(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        ConfigSnapshot config = useMergeConfig(false, true);

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantingCustomMenu menu = enchantingMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);

            menu.getSlot(0).setByPlayer(enchantedBook(sharpness, 5));
            player.containerMenu = menu;

            //? if >=26.1 {
            menu.clicked(2, 0, ContainerInput.PICKUP, player);
            //?} else {
            /*menu.clicked(2, 0, ClickType.PICKUP, player);
            *///?}

            assertTrue(helper, player.containerMenu.getCarried().is(Items.ENCHANTED_BOOK), "Taking a split book should put that book on the cursor");
            assertEnchantmentLevel(helper, player.containerMenu.getCarried(), sharpness, 4, "Taken split book should be one level lower than the source");
            assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), sharpness, 4, "Source book should only drop by one level in incremental split mode");
            assertEnchantmentLevel(helper, menu.getSlot(2).getItem(), sharpness, 3, "Generated split books should refresh from the new source level");
            assertEnchantmentLevel(helper, menu.getSlot(3).getItem(), sharpness, 3, "Generated split pair should refresh from the new source level");

            helper.succeed();
        } finally {
            config.restore();
        }
    }
    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableQuickMoveBookIntoInputUpdatesTool(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        ConfigSnapshot config = useMergeConfig(false, false);

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantingCustomMenu menu = enchantingMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
            ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
            sword.enchant(sharpness, 4);

            menu.getSlot(0).setByPlayer(sword);
            player.getInventory().setItem(0, enchantedBook(sharpness, 1));

            int firstHotbarSlot = EnchantingCustomMenu.ENCHANTMENT_CUSTOM_TABLE_SLOT_SIZE + 27;
            ItemStack moved = menu.quickMoveStack(player, firstHotbarSlot);

            assertTrue(helper, moved.is(Items.ENCHANTED_BOOK), "Quick-moving an enchanted book should move the book stack");
            assertTrue(helper, player.getInventory().getItem(0).isEmpty(), "Quick-moving should consume the source inventory book");
            assertTrue(helper, menu.getSlot(1).getItem().isEmpty(), "Quick-moving into the input book slot should leave that slot empty");
            assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), sharpness, 5, "Quick-moving into the input book slot should merge into the tool");

            helper.succeed();
        } finally {
            config.restore();
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableDragInsertBookIntoGeneratedSlotUpdatesTool(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        ConfigSnapshot config = useMergeConfig(false, false);

        try {
            Player player = helper.makeMockPlayer(GameType.CREATIVE);
            EnchantingCustomMenu menu = enchantingMenu(helper, player);
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
            ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
            sword.enchant(sharpness, 4);

            menu.getSlot(0).setByPlayer(sword);

            ItemStack carriedBook = enchantedBook(sharpness, 1);
            ItemStack remaining = menu.getSlot(3).safeInsert(carriedBook);
            menu.getSlot(3).setChanged();

            assertTrue(helper, remaining.isEmpty(), "Drag-inserting an enchanted book should consume the carried book");
            assertTrue(helper, menu.getSlot(3).getItem().isEmpty(), "Drag-inserting into a generated slot should leave that slot empty");
            assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), sharpness, 5, "Drag-inserting into a generated slot should merge into the tool");

            helper.succeed();
        } finally {
            config.restore();
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableKeepsToolInBlockStorageAfterMenuClose(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        Player player = helper.makeMockPlayer(GameType.CREATIVE);
        EnchantingCustomMenu menu = enchantingMenu(helper, player);
        Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
        ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
        sword.enchant(sharpness, 3);

        menu.getSlot(0).setByPlayer(sword);
        menu.removed(player);

        EnchantingCustomTableBlockEntity blockEntity = blockEntity(
                helper,
                ENCHANTING_CUSTOM_TABLE_POS,
                EnchantingCustomTableBlockEntity.class
        );
        assertEnchantmentLevel(
                helper,
                blockEntity.getInventory().getStackInSlot(EnchantingCustomTableBlockEntity.TOOL_SLOT),
                sharpness,
                3,
                "Closing the menu should keep the tool stored in the block entity"
        );

        helper.succeed();
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableAutomationAppliesAcceptedBook(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        ConfigSnapshot config = useMergeConfig(false, false);

        try {
            EnchantingCustomTableBlockEntity blockEntity = blockEntity(
                    helper,
                    ENCHANTING_CUSTOM_TABLE_POS,
                    EnchantingCustomTableBlockEntity.class
            );
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
            ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
            sword.enchant(sharpness, 4);
            blockEntity.getInventory().setStackInSlot(EnchantingCustomTableBlockEntity.TOOL_SLOT, sword);

            //? if >=1.21.9 {
            ResourceHandler<ItemResource> handler = helper.getLevel().getCapability(
                    Capabilities.Item.BLOCK,
                    helper.absolutePos(ENCHANTING_CUSTOM_TABLE_POS),
                    Direction.UP
            );
            //?} else {
            /*IItemHandler handler = helper.getLevel().getCapability(
                    Capabilities.ItemHandler.BLOCK,
                    helper.absolutePos(ENCHANTING_CUSTOM_TABLE_POS),
                    Direction.UP
            );
            *///?}

            assertTrue(helper, handler != null, "Custom table should expose an item handler capability");
            ItemStack acceptedBook = enchantedBook(sharpness, 1);
            //? if >=1.21.9 {
            assertTrue(helper, !ResourceHandlerUtil.isFull(handler), "Automation input should not look full while the tool can accept books");
            assertTrue(helper, handler.getCapacityAsLong(0, ItemResource.EMPTY) == 1, "Automation input should expose empty-slot capacity for hoppers");
            assertTrue(helper, handler.getCapacityAsLong(0, ItemResource.of(acceptedBook)) == 1, "Automation input should expose capacity for accepted books");
            //?}
            assertTrue(helper, insertStack(handler, 0, acceptedBook).isEmpty(), "Automation should consume an accepted enchanted book");
            assertTrue(helper, extractStack(handler, 0, 1).isEmpty(), "Automation should not extract the stored tool");
            assertEnchantmentLevel(
                    helper,
                    blockEntity.getInventory().getStackInSlot(EnchantingCustomTableBlockEntity.TOOL_SLOT),
                    sharpness,
                    5,
                    "Automation should apply the accepted book to the stored tool"
            );

            helper.succeed();
        } finally {
            config.restore();
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableAutomationRejectsInvalidBook(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        ConfigSnapshot config = useMergeConfig(true, false);

        try {
            EnchantingCustomTableBlockEntity blockEntity = blockEntity(
                    helper,
                    ENCHANTING_CUSTOM_TABLE_POS,
                    EnchantingCustomTableBlockEntity.class
            );
            Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
            ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
            sword.enchant(sharpness, sharpness.value().getMaxLevel());
            blockEntity.getInventory().setStackInSlot(EnchantingCustomTableBlockEntity.TOOL_SLOT, sword);

            //? if >=1.21.9 {
            ResourceHandler<ItemResource> handler = helper.getLevel().getCapability(
                    Capabilities.Item.BLOCK,
                    helper.absolutePos(ENCHANTING_CUSTOM_TABLE_POS),
                    Direction.UP
            );
            //?} else {
            /*IItemHandler handler = helper.getLevel().getCapability(
                    Capabilities.ItemHandler.BLOCK,
                    helper.absolutePos(ENCHANTING_CUSTOM_TABLE_POS),
                    Direction.UP
            );
            *///?}
            ItemStack rejected = insertStack(handler, 0, enchantedBook(sharpness, sharpness.value().getMaxLevel()));

            assertTrue(helper, !rejected.isEmpty(), "Automation should return a book that cannot be merged");
            assertEnchantmentLevel(
                    helper,
                    blockEntity.getInventory().getStackInSlot(EnchantingCustomTableBlockEntity.TOOL_SLOT),
                    sharpness,
                    sharpness.value().getMaxLevel(),
                    "Rejected automation input should leave the stored tool unchanged"
            );

            helper.succeed();
        } finally {
            config.restore();
        }
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableRemovingGeneratedBookSubtractsFromTool(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        Player player = helper.makeMockPlayer(GameType.CREATIVE);
        EnchantingCustomMenu menu = enchantingMenu(helper, player);
        Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
        ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
        sword.enchant(sharpness, 5);

        menu.getSlot(0).setByPlayer(sword);
        player.containerMenu = menu;

        //? if >=26.1 {
        menu.clicked(2, 0, ContainerInput.PICKUP, player);
        //?} else {
        /*menu.clicked(2, 0, ClickType.PICKUP, player);
        *///?}

        assertTrue(helper, player.containerMenu.getCarried().is(Items.ENCHANTED_BOOK), "Taking a generated book should put that book on the cursor");
        assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), sharpness, 0, "Removing a generated book should remove the matching tool enchantment");
        assertTrue(helper, menu.getSlot(2).getItem().isEmpty(), "Generated books should clear after the source enchantment is removed");

        helper.succeed();
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableEmptyGeneratedSlotClickDoesNotRestoreStaleBook(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        Player player = helper.makeMockPlayer(GameType.CREATIVE);
        EnchantingCustomMenu menu = enchantingMenu(helper, player);
        Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
        ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
        sword.enchant(sharpness, 5);

        menu.getSlot(0).setByPlayer(sword);
        player.containerMenu = menu;

        assertTrue(helper, menu.getSlot(2).getItem().is(Items.ENCHANTED_BOOK), "Generated slot should start with a book");
        menu.getSlot(2).set(ItemStack.EMPTY);
        player.containerMenu.setCarried(ItemStack.EMPTY);

        //? if >=26.1 {
        menu.clicked(2, 0, ContainerInput.PICKUP, player);
        //?} else {
        /*menu.clicked(2, 0, ClickType.PICKUP, player);
        *///?}

        assertTrue(helper, player.containerMenu.getCarried().isEmpty(), "Clicking an empty generated slot should not pick up a stale book");
        assertTrue(helper, menu.getSlot(2).getItem().isEmpty(), "Empty generated slot should stay empty instead of redrawing a stale cached book");
        assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), sharpness, 5, "Empty slot click should not modify the tool");

        helper.succeed();
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableGeneratedSlotHolesSurviveBroadcastAfterRemoval(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        Player player = helper.makeMockPlayer(GameType.CREATIVE);
        EnchantingCustomMenu menu = enchantingMenu(helper, player);
        Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
        Holder<Enchantment> unbreaking = enchantment(helper, Enchantments.UNBREAKING);
        ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
        sword.enchant(sharpness, 5);
        sword.enchant(unbreaking, 3);

        menu.getSlot(0).setByPlayer(sword);
        player.containerMenu = menu;

        assertTrue(helper, menu.getSlot(2).getItem().is(Items.ENCHANTED_BOOK), "First generated slot should contain a book");
        ItemStack secondGeneratedBook = menu.getSlot(3).getItem().copy();
        assertTrue(helper, secondGeneratedBook.is(Items.ENCHANTED_BOOK), "Second generated slot should contain a book");

        //? if >=26.1 {
        menu.clicked(2, 0, ContainerInput.PICKUP, player);
        //?} else {
        /*menu.clicked(2, 0, ClickType.PICKUP, player);
        *///?}
        menu.broadcastChanges();

        assertTrue(helper, menu.getSlot(2).getItem().isEmpty(), "Broadcast should not refill a generated slot hole after menu-owned removal");
        assertTrue(
                helper,
                ItemStack.isSameItemSameComponents(menu.getSlot(3).getItem(), secondGeneratedBook),
                "Broadcast should keep later generated books in their current slots instead of compacting the page"
        );

        helper.succeed();
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableGeneratedSlotClickPreservesVisibleHolesWithStaleCache(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        Player player = helper.makeMockPlayer(GameType.CREATIVE);
        EnchantingCustomMenu menu = enchantingMenuWithTwoGeneratedBooks(helper, player);
        ItemStack secondGeneratedBook = menu.getSlot(3).getItem().copy();

        menu.getSlot(2).set(ItemStack.EMPTY);
        player.containerMenu = menu;
        player.containerMenu.setCarried(ItemStack.EMPTY);

        //? if >=26.1 {
        menu.clicked(3, 0, ContainerInput.PICKUP, player);
        //?} else {
        /*menu.clicked(3, 0, ClickType.PICKUP, player);
        *///?}

        assertTrue(helper, player.containerMenu.getCarried().is(Items.ENCHANTED_BOOK), "Clicking the second generated book should put that book on the cursor");
        assertTrue(
                helper,
                ItemStack.isSameItemSameComponents(player.containerMenu.getCarried(), secondGeneratedBook),
                "Clicking should take the visible generated book, not a stale cached book"
        );
        assertTrue(helper, menu.getSlot(2).getItem().isEmpty(), "Taking another generated book should not redraw a stale book into a visible hole");
        assertTrue(helper, menu.getSlot(3).getItem().isEmpty(), "The taken generated book slot should be cleared");

        helper.succeed();
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableGeneratedSlotQuickMovePreservesVisibleHolesWithStaleCache(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        Player player = helper.makeMockPlayer(GameType.CREATIVE);
        EnchantingCustomMenu menu = enchantingMenuWithTwoGeneratedBooks(helper, player);
        ItemStack secondGeneratedBook = menu.getSlot(3).getItem().copy();

        menu.getSlot(2).set(ItemStack.EMPTY);

        ItemStack moved = menu.quickMoveStack(player, 3);

        assertTrue(helper, moved.is(Items.ENCHANTED_BOOK), "Quick-moving the second generated book should move a generated book stack");
        assertTrue(
                helper,
                ItemStack.isSameItemSameComponents(moved, secondGeneratedBook),
                "Quick-moving should take the visible generated book, not a stale cached book"
        );
        assertTrue(helper, menu.getSlot(2).getItem().isEmpty(), "Quick-moving another generated book should not redraw a stale book into a visible hole");
        assertTrue(helper, menu.getSlot(3).getItem().isEmpty(), "The quick-moved generated book slot should be cleared");

        helper.succeed();
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableQuickMoveGeneratedBookSubtractsFromTool(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        Player player = helper.makeMockPlayer(GameType.CREATIVE);
        EnchantingCustomMenu menu = enchantingMenu(helper, player);
        Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
        ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
        sword.enchant(sharpness, 5);

        menu.getSlot(0).setByPlayer(sword);

        ItemStack moved = menu.quickMoveStack(player, 2);

        assertTrue(helper, moved.is(Items.ENCHANTED_BOOK), "Quick-moving a generated book should move that book stack");
        assertTrue(helper, player.getInventory().contains(moved), "Quick-moving a generated book should place it in the player inventory");
        assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), sharpness, 0, "Quick-moving a generated book should remove the matching tool enchantment");
        assertTrue(helper, menu.getSlot(2).getItem().isEmpty(), "Generated books should clear after the source enchantment is quick-moved");

        helper.succeed();
    }

    //? if <1.21.5 {
    /*@GameTest(template = "gametest/empty", timeoutTicks = 40)
    *///?}
    public static void customTableExportAllEnchantmentsMarksStoredToolChanged(GameTestHelper helper) {
        helper.setBlock(ENCHANTING_CUSTOM_TABLE_POS, ModBlocks.ENCHANTING_CUSTOM_TABLE_BLOCK.get());

        Player player = helper.makeMockPlayer(GameType.CREATIVE);
        EnchantingCustomMenu menu = enchantingMenu(helper, player);
        EnchantingCustomTableBlockEntity blockEntity = blockEntity(
                helper,
                ENCHANTING_CUSTOM_TABLE_POS,
                EnchantingCustomTableBlockEntity.class
        );
        Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
        ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
        sword.enchant(sharpness, 5);

        menu.getSlot(0).setByPlayer(sword);
        int versionBeforeExport = blockEntity.getInventoryVersion();

        menu.exportAllEnchantments();

        assertEnchantmentLevel(helper, menu.getSlot(0).getItem(), sharpness, 0, "Exporting should remove the enchantment from the stored tool");
        assertTrue(helper,
                blockEntity.getInventoryVersion() > versionBeforeExport,
                "Exporting enchantments should mark stored tool enchantments as changed"
        );
        assertTrue(helper, menu.currentPage == 0 && menu.totalPage == 1,
                "The stored tool should keep one empty page after export");
        assertTrue(helper, menu.getSlot(2).getItem().isEmpty(), "Export should clear the generated book");

        menu.exportAllEnchantments();
        assertTrue(helper, menu.currentPage == 0 && menu.totalPage == 1,
                "Exporting again should keep the same page");
        menu.getSlot(0).setByPlayer(ItemStack.EMPTY);
        menu.exportAllEnchantments();
        assertTrue(helper, menu.currentPage == 0 && menu.totalPage == 0,
                "An empty tool slot should have no pages");

        helper.succeed();
    }

    private static FriendlyByteBuf menuData(BlockPos pos) {
        return new FriendlyByteBuf(Unpooled.buffer()).writeBlockPos(pos);
    }

    private static EnchantingCustomMenu enchantingMenu(GameTestHelper helper, Player player) {
        BlockPos pos = helper.absolutePos(ENCHANTING_CUSTOM_TABLE_POS);
        movePlayerTo(player, pos);
        return new EnchantingCustomMenu(1, player.getInventory(), menuData(pos));
    }

    private static EnchantingCustomMenu enchantingMenuWithTwoGeneratedBooks(GameTestHelper helper, Player player) {
        EnchantingCustomMenu menu = enchantingMenu(helper, player);
        Holder<Enchantment> sharpness = enchantment(helper, Enchantments.SHARPNESS);
        Holder<Enchantment> unbreaking = enchantment(helper, Enchantments.UNBREAKING);
        ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
        sword.enchant(sharpness, 5);
        sword.enchant(unbreaking, 3);

        menu.getSlot(0).setByPlayer(sword);
        assertTrue(helper, menu.getSlot(2).getItem().is(Items.ENCHANTED_BOOK), "First generated slot should contain a book");
        assertTrue(helper, menu.getSlot(3).getItem().is(Items.ENCHANTED_BOOK), "Second generated slot should contain a book");
        return menu;
    }

    private static EnchantmentConversionMenu conversionMenu(GameTestHelper helper, Player player) {
        BlockPos pos = helper.absolutePos(ENCHANTMENT_CONVERSION_TABLE_POS);
        movePlayerTo(player, pos);
        return new EnchantmentConversionMenu(2, player.getInventory(), menuData(pos));
    }

    private static Holder<Enchantment> enchantment(GameTestHelper helper, net.minecraft.resources.ResourceKey<Enchantment> key) {
        //? if >=1.21.2 {
        return helper.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(key).orElseThrow();
        //?} else {
        /*return helper.getLevel().registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(key);
        *///?}
    }

    private static <T extends BlockEntity> T blockEntity(GameTestHelper helper, BlockPos pos, Class<T> type) {
        //? if >=1.21.5 {
        return helper.getBlockEntity(pos, type);
        //?} else {
        /*return type.cast(helper.getBlockEntity(pos));
        *///?}
    }

    private static String enchantmentId(GameTestHelper helper, Holder<Enchantment> enchantment) {
        return EnchantmentUtils.getCoreEnchantmentKey(helper.getLevel(), enchantment).asString();
    }

    private static ItemStack enchantedBook(Holder<Enchantment> enchantment, int level) {
        ItemStack book = new ItemStack(Items.ENCHANTED_BOOK);
        book.enchant(enchantment, level);
        return book;
    }

    //? if >=1.21.9 {
    private static ItemStack stackInSlot(ResourceHandler<ItemResource> handler, int slot) {
        return handler.getResource(slot).toStack(handler.getAmountAsInt(slot));
    }

    private static ItemStack insertStack(ResourceHandler<ItemResource> handler, int slot, ItemStack stack) {
        if (stack.isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemResource resource = ItemResource.of(stack);
        try (Transaction transaction = Transaction.open(null)) {
            int inserted = handler.insert(slot, resource, stack.getCount(), transaction);
            transaction.commit();
            return stack.copyWithCount(stack.getCount() - inserted);
        }
    }

    private static ItemStack extractStack(ResourceHandler<ItemResource> handler, int slot, int amount) {
        ItemResource resource = handler.getResource(slot);
        if (resource.isEmpty()) {
            return ItemStack.EMPTY;
        }
        try (Transaction transaction = Transaction.open(null)) {
            int extracted = handler.extract(slot, resource, amount, transaction);
            transaction.commit();
            return resource.toStack(extracted);
        }
    }
    //?} else {
    /*private static ItemStack stackInSlot(IItemHandler handler, int slot) {
        return handler.getStackInSlot(slot);
    }

    private static ItemStack insertStack(IItemHandler handler, int slot, ItemStack stack) {
        return handler.insertItem(slot, stack, false);
    }

    private static ItemStack extractStack(IItemHandler handler, int slot, int amount) {
        return handler.extractItem(slot, amount, false);
    }
    *///?}

    private static ConfigSnapshot useMergeConfig(boolean enforceEnchantmentLevelLimit, boolean incrementalSameLevelMerge) {
        ConfigSnapshot snapshot = new ConfigSnapshot(
                Config.enforceEnchantmentLevelLimit,
                Config.incrementalSameLevelMerge
        );
        Config.enforceEnchantmentLevelLimit = enforceEnchantmentLevelLimit;
        Config.incrementalSameLevelMerge = incrementalSameLevelMerge;
        return snapshot;
    }

    private record ConfigSnapshot(boolean enforceEnchantmentLevelLimit, boolean incrementalSameLevelMerge) {
        private void restore() {
            Config.enforceEnchantmentLevelLimit = enforceEnchantmentLevelLimit;
            Config.incrementalSameLevelMerge = incrementalSameLevelMerge;
        }
    }

    private static void movePlayerTo(Player player, BlockPos pos) {
        //? if >=1.21.5 {
        player.snapTo(pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, 0.0F, 0.0F);
        //?} else {
        /*player.moveTo(pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, 0.0F, 0.0F);
        *///?}
    }
}
