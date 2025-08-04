package com.example.infinitevisionkeepinventory;

import net.minecraftforge.fml.common.Mod;

/**
 * Main mod class. Registers the mod with Forge.
 */
@Mod(InfiniteVisionKeepInventory.MODID)
public class InfiniteVisionKeepInventory {
    // Mod ID
    public static final String MODID = "infinitevisionkeepinventory";

    /**
     * Construct the mod. Initialization is handled via event subscribers.
     */
    public InfiniteVisionKeepInventory() {
        // Nothing needed here; events are registered via annotations.
    }
}
