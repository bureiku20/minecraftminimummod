package com.example.infinitevisionkeepinventory;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraft.world.GameRules;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Handles common (server-side) events such as applying night vision and enabling keepInventory.
 */
@Mod.EventBusSubscriber(modid = InfiniteVisionKeepInventory.MODID)
public class CommonEvents {

    /**
     * Give players infinite night vision by reapplying the effect every tick.
     */
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        PlayerEntity player = event.player;
        if (!player.level.isClientSide) {
            // Duration of 220 ticks prevents screen flicker when reapplying.
            EffectInstance effect = new EffectInstance(Effects.NIGHT_VISION, 220, 0, false, false);
            player.addEffect(effect);
        }
    }

    /**
     * Set the keepInventory game rule to true whenever a server world loads.
     */
    @SubscribeEvent
    public static void onWorldLoad(WorldEvent.Load event) {
        if (event.getWorld() instanceof ServerWorld) {
            ServerWorld world = (ServerWorld) event.getWorld();
            world.getGameRules().getRule(GameRules.RULE_KEEPINVENTORY).set(true, world.getServer());
        }
    }
}
