package com.austinplays.harderxdiamonds.loot;

import com.google.common.base.Suppliers;
import com.google.gson.JsonObject;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.function.Supplier;

public class OreFragmentModifier extends LootModifier {
    private final Item fragmentItem;

    public static final Supplier<MapCodec<OreFragmentModifier>> CODEC = Suppliers.memoize(() ->
            RecordCodecBuilder.mapCodec(instance ->
                    LootModifier.codecStart(instance)
                            .and(ForgeRegistries.ITEMS.getCodec()
                                    .fieldOf("item")
                                    .forGetter(mod -> mod.fragmentItem))
                            .apply(instance, OreFragmentModifier::new)
            )
    );

    public OreFragmentModifier(LootItemCondition[] conditions, Item fragmentItem) {
        super(conditions);
        this.fragmentItem = fragmentItem;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        // Remove all vanilla raw drops
        generatedLoot.removeIf(stack -> {
            // Match vanilla raw ore items by your criteria
            Item item = stack.getItem();
            return item == Items.RAW_IRON || item == Items.RAW_GOLD || item == Items.DIAMOND;
        });

        // Add the fragment item (adjust count if you want)
        generatedLoot.add(new ItemStack(fragmentItem, 1));
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC.get();
    }
}