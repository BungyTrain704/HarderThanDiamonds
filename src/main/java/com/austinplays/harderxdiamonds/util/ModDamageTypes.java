package com.austinplays.harderxdiamonds.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageType;

public interface ModDamageTypes {
    ResourceKey<DamageType> PUNCHED_LOG = ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.withDefaultNamespace("punched_log"));
    static void bootstrap(BootstrapContext<DamageType> pContext) {
        pContext.register(PUNCHED_LOG, new DamageType("punched_log", 0.1F, DamageEffects.HURT));
    }
}
