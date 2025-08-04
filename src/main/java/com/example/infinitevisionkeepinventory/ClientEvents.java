package com.example.infinitevisionkeepinventory;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

/**
 * Handles client-side key input events.
 */
@Mod.EventBusSubscriber(modid = InfiniteVisionKeepInventory.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientEvents {
    // Key binding for deleting the held item
    private static final KeyBinding DELETE_KEY = new KeyBinding(
            "key.infinitevisionkeepinventory.delete",
            KeyConflictContext.IN_GAME,
            GLFW.GLFW_KEY_F6,
            "key.categories.misc"
    );

    /**
     * Register the key binding during client setup.
     */
    @SubscribeEvent
    public static void onClientSetup(net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent event) {
        ClientRegistry.registerKeyBinding(DELETE_KEY);
    }
}

/**
 * Listens for key presses on the Forge event bus (not lifecycle bus).
 */
@Mod.EventBusSubscriber(modid = InfiniteVisionKeepInventory.MODID, value = Dist.CLIENT)
class ClientKeyHandler {

    /**
     * When F6 is pressed, remove the item in the player's main hand.
     */
    @SubscribeEvent
    public static void onKeyInput(InputEvent.KeyInputEvent event) {
        if (event.getKey() == ClientEvents.DELETE_KEY.getKey().getValue() && event.getAction() == GLFW.GLFW_PRESS) {
            Minecraft mc = Minecraft.getInstance();
            PlayerEntity player = mc.player;
            if (player != null) {
                // Remove the item in the main hand
                player.setItemInHand(Hand.MAIN_HAND, ItemStack.EMPTY);
            }
        }
    }
}
