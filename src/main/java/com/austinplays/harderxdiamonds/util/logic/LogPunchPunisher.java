package com.austinplays.harderxdiamonds.util.logic;

import com.austinplays.harderxdiamonds.util.ModDamageTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.*;

@Mod.EventBusSubscriber(modid = "harderxdiamonds")
public class LogPunchPunisher {

    // Track players currently attempting to punch a log and the log position they're targeting
    private static final Map<UUID, BlockPos> punchingPlayers = new HashMap<>();

    // Build a DamageSource using the DamageType holder from the registry.
    // We can't keep this as a static final because it must be looked up from the level's RegistryAccess.
    private static DamageSource getPunchedLogDamage(Player player) {
        ResourceKey<DamageType> key = ResourceKey.create(Registries.DAMAGE_TYPE,
                ResourceLocation.fromNamespaceAndPath("harderxdiamonds", "punched_log"));
        Holder<DamageType> type = player.level()
                .registryAccess()
                .registryOrThrow(Registries.DAMAGE_TYPE)
                .getHolderOrThrow(key);
        return new DamageSource(type, player);
    }

    // Player started left-clicking a block (attempt to mine)
    @SubscribeEvent
    public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        if (event.getLevel().isClientSide()) return;

        Player player = event.getEntity();
        if (player.isCreative() || player.isSpectator()) return;

        BlockState state = event.getLevel().getBlockState(event.getPos());
        if (!state.is(BlockTags.LOGS)) return;

        ItemStack main = player.getMainHandItem();
        if (main.getItem() instanceof AxeItem) {
            punchingPlayers.remove(player.getUUID());
            return; // allowed with mainhand axe
        }

        // Record the block position the player is targeting and apply instant first-hit damage
        punchingPlayers.put(player.getUUID(), event.getPos());

        float instantDamage = 6.0F + player.getRandom().nextFloat() * 2.0F;
        player.hurt(getPunchedLogDamage(player), instantDamage);
    }

    // Per-tick logic: keep the tracker responsive and apply damage once per second
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (player.level().isClientSide()) return;

        UUID id = player.getUUID();
        if (!punchingPlayers.containsKey(id)) return;

        // quick responsiveness checks every tick:
        //  - Are they still looking at the same block position?
        //  - Is that block still a log?
        //  - Are they still in Survival/Adventure and not holding an axe in main hand?
        BlockPos recordedPos = punchingPlayers.get(id);

        // Raycast to see what they're currently looking at (server-side)
        HitResult hit = player.pick(6.0D, 0.0F, false); // 6.0D reach is slightly generous
        if (hit.getType() != HitResult.Type.BLOCK) {
            punchingPlayers.remove(id);
            return;
        }

        BlockPos currentPos = ((BlockHitResult) hit).getBlockPos();
        if (!currentPos.equals(recordedPos)) {
            punchingPlayers.remove(id);
            return;
        }

        BlockState state = player.level().getBlockState(recordedPos);
        if (!state.is(BlockTags.LOGS)) {
            punchingPlayers.remove(id);
            return;
        }

        ItemStack main = player.getMainHandItem();
        if (main.getItem() instanceof AxeItem || player.isCreative() || player.isSpectator()) {
            punchingPlayers.remove(id);
            return;
        }

        // Apply damage once every 20 ticks (1 second)
        if (player.tickCount % 20 == 0) {
            float damage = 6.0F + player.getRandom().nextFloat() * 2.0F;
            player.hurt(getPunchedLogDamage(player), damage);
            if (player.isDeadOrDying()) {
                punchingPlayers.remove(id);
            }
        }
    }

    // Cleanup when player leaves (prevents stale entries)
    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity() != null) {
            punchingPlayers.remove(event.getEntity().getUUID());
        }
    }
}