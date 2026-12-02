package com.caiocesarmods.caioclimates.Util;

import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import org.lwjgl.glfw.GLFW;

public class ModKeybinds {

    public static final KeyBinding SHOW_HUD = new KeyBinding("key.caioclimates.show_hud",
            GLFW.GLFW_KEY_H, "key.categories.caioclimates");

    public static boolean showHUD = false;

    public static void register() {
        ClientRegistry.registerKeyBinding(SHOW_HUD);
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {

        if (event.phase != TickEvent.Phase.END) return;

        while (SHOW_HUD.isPressed()) {
            showHUD = !showHUD;
        }
    }
}
