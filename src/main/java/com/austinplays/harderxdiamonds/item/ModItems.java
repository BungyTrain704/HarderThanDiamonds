package com.austinplays.harderxdiamonds.item;

import com.austinplays.harderxdiamonds.HarderThanDiamonds;
import com.austinplays.harderxdiamonds.item.custom.tools.tiers.ModTiers;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, HarderThanDiamonds.MOD_ID);

    public static final RegistryObject<Item> PLANT_FIBER = ITEMS.register("plant_fiber",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> FLOWER_FIBER = ITEMS.register("flower_fiber",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> FIBER_THREAD = ITEMS.register("fiber_thread",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> REINFORCED_STICK = ITEMS.register("reinforced_stick",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> FLINT_AXE = ITEMS.register("flint_axe",
            () -> new AxeItem(ModTiers.FLINT, new Item.Properties().attributes(AxeItem.createAttributes
                    (ModTiers.FLINT, 5, -3.6f))));

    public static final RegistryObject<Item> COAL_FRAGMENT = ITEMS.register("coal_fragment",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> IRON_FRAGMENT = ITEMS.register("iron_fragment",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> GOLD_FRAGMENT = ITEMS.register("gold_fragment",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> LAPIS_FRAGMENT = ITEMS.register("lapis_fragment",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> DIAMOND_FRAGMENT = ITEMS.register("diamond_fragment",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
