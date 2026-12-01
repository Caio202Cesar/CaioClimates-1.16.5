package com.caiocesarmods.caioclimates.Util;

import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import org.lwjgl.glfw.GLFW;

public class ModKeybinds {
    public static final KeyBinding SHOW_HUD = new KeyBinding(
            "key.caioclimates.show_hud",
            GLFW.GLFW_KEY_H, // choose any default key
            "key.categories.caioclimates"
    );

    public static void register() {
        ClientRegistry.registerKeyBinding(SHOW_HUD);
    }
}
