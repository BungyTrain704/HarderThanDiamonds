package com.austinplays.harderxdiamonds.item.custom.tools.tiers;

import com.austinplays.harderxdiamonds.util.ModTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;

public class ModTiers {
    public static final Tier FLINT = new ForgeTier(
            450, 1.6F, 0, 5, ModTags.Blocks.NEEDS_FLINT_TOOL,
            () -> Ingredient.of(Items.FLINT), ModTags.Blocks.INCORRECT_FOR_FLINT_TOOL
    );
}
