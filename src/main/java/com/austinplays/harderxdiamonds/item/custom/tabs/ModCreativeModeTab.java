package com.austinplays.harderxdiamonds.item.custom.tabs;

import com.austinplays.harderxdiamonds.HarderThanDiamonds;
import com.austinplays.harderxdiamonds.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HarderThanDiamonds.MOD_ID);

    public static final RegistryObject<CreativeModeTab> HARDER_THAN_DIAMONDS = CREATIVE_MODE_TABS.register("harder_than_diamonds",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.PLANT_FIBER.get()))
                    .title(Component.translatable("creativetab.harderxdiamonds.harder_than_diamonds"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.PLANT_FIBER.get());
                        pOutput.accept(ModItems.FLOWER_FIBER.get());
                        pOutput.accept(ModItems.FIBER_THREAD.get());
                        pOutput.accept(ModItems.REINFORCED_STICK.get());
                        pOutput.accept(ModItems.FLINT_AXE.get());

                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
