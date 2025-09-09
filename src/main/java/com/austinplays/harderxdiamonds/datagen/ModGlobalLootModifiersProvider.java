package com.austinplays.harderxdiamonds.datagen;

import com.austinplays.harderxdiamonds.HarderThanDiamonds;
import com.austinplays.harderxdiamonds.item.ModItems;
import com.austinplays.harderxdiamonds.loot.AddItemModifier;
import com.austinplays.harderxdiamonds.loot.OreFragmentModifier;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraftforge.common.data.GlobalLootModifierProvider;

import java.util.concurrent.CompletableFuture;

public class ModGlobalLootModifiersProvider extends GlobalLootModifierProvider {
    public ModGlobalLootModifiersProvider(CompletableFuture<HolderLookup.Provider> lookupProvider, PackOutput output) {
        super(output, HarderThanDiamonds.MOD_ID, lookupProvider);
    }

    @Override
    protected void start(HolderLookup.Provider registries) {
        add("plant_fiber_from_short_grass", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.SHORT_GRASS).build(),
                LootItemRandomChanceCondition.randomChance(0.38f).build()}, ModItems.PLANT_FIBER.get()));

        add("plant_fiber_from_tall_grass", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.TALL_GRASS).build(),
                LootItemRandomChanceCondition.randomChance(0.65f).build()}, ModItems.PLANT_FIBER.get()));

        add("flower_fiber_from_poppy", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.POPPY).build(),
                LootItemRandomChanceCondition.randomChance(0.25f).build()}, ModItems.FLOWER_FIBER.get()));

        add("flower_fiber_from_dandelion", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.DANDELION).build(),
                LootItemRandomChanceCondition.randomChance(0.25f).build()}, ModItems.FLOWER_FIBER.get()));

        add("flower_fiber_from_sunflower", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.SUNFLOWER).build(),
                LootItemRandomChanceCondition.randomChance(0.40f).build()}, ModItems.FLOWER_FIBER.get()));

        add("flower_fiber_from_orchid", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.BLUE_ORCHID).build(),
                LootItemRandomChanceCondition.randomChance(0.30f).build()}, ModItems.FLOWER_FIBER.get()));

        add("flower_fiber_from_allium", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.ALLIUM).build(),
                LootItemRandomChanceCondition.randomChance(0.20f).build()}, ModItems.FLOWER_FIBER.get()));

        add("flower_fiber_from_azure_bluet", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.ALLIUM).build(),
                LootItemRandomChanceCondition.randomChance(0.15f).build()}, ModItems.FLOWER_FIBER.get()));

        add("flower_fiber_from_tulip_1", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.ORANGE_TULIP).build(),
                LootItemRandomChanceCondition.randomChance(0.25f).build()}, ModItems.FLOWER_FIBER.get()));

        add("flower_fiber_from_tulip_2", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.PINK_TULIP).build(),
                LootItemRandomChanceCondition.randomChance(0.25f).build()}, ModItems.FLOWER_FIBER.get()));

        add("flower_fiber_from_tulip_3", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.RED_TULIP).build(),
                LootItemRandomChanceCondition.randomChance(0.25f).build()}, ModItems.FLOWER_FIBER.get()));

        add("flower_fiber_from_tulip_4", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.WHITE_TULIP).build(),
                LootItemRandomChanceCondition.randomChance(0.25f).build()}, ModItems.FLOWER_FIBER.get()));

        add("flower_fiber_from_daisy", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.OXEYE_DAISY).build(),
                LootItemRandomChanceCondition.randomChance(0.25f).build()}, ModItems.FLOWER_FIBER.get()));

        add("flower_fiber_from_cornflower", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.CORNFLOWER).build(),
                LootItemRandomChanceCondition.randomChance(0.25f).build()}, ModItems.FLOWER_FIBER.get()));

        add("flower_fiber_from_valley_lily", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.LILY_OF_THE_VALLEY).build(),
                LootItemRandomChanceCondition.randomChance(0.25f).build()}, ModItems.FLOWER_FIBER.get()));

        add("flower_fiber_from_torchflower_1", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.TORCHFLOWER).build(),
                LootItemRandomChanceCondition.randomChance(0.40f).build()}, ModItems.FLOWER_FIBER.get()));

        add("flower_fiber_from_torchflower_2", new AddItemModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.TORCHFLOWER_CROP).build(),
                LootItemRandomChanceCondition.randomChance(0.40f).build()}, ModItems.FLOWER_FIBER.get()));

        add("iron_fragment", new OreFragmentModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.IRON_ORE).build()
        }, ModItems.IRON_FRAGMENT.get()));

        add("deepslate_iron_fragment", new OreFragmentModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.DEEPSLATE_IRON_ORE).build()
                }, ModItems.IRON_FRAGMENT.get()));

        add("gold_fragment", new OreFragmentModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.GOLD_ORE).build()
        }, ModItems.GOLD_FRAGMENT.get()));

        add("deepslate_gold_fragment", new OreFragmentModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.DEEPSLATE_GOLD_ORE).build()
        }, ModItems.GOLD_FRAGMENT.get()));

        add("diamond_fragment", new OreFragmentModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.DIAMOND_ORE).build()
        }, ModItems.DIAMOND_FRAGMENT.get()));

        add("deepslate_diamond_fragment", new OreFragmentModifier(new LootItemCondition[] {
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.DEEPSLATE_DIAMOND_ORE).build()
        }, ModItems.DIAMOND_FRAGMENT.get()));

    }
}