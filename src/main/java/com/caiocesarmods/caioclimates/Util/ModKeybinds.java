package com.caiocesarmods.caioclimates.Util;

import com.caiocesarmods.caioclimates.CaioClimates;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = CaioClimates.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModKeybinds {

    public static final KeyBinding SHOW_HUD = new KeyBinding("key.caioclimates.show_hud",
            GLFW.GLFW_KEY_H, "key.categories.caioclimates");

    public static boolean showHUD = false;
    public static boolean hasShownHint = false;

    public static void register() {
        ClientRegistry.registerKeyBinding(SHOW_HUD);
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {

        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();

        if (mc.player == null) {
            hasShownHint = false;
            return;
        }

        // Display the HUD instruction when entering a world.
        if (!hasShownHint) {

            ITextComponent keyName = new TranslationTextComponent(
                    SHOW_HUD.getKey().getTranslationKey()
            );

            ITextComponent message = new TranslationTextComponent(
                    "hud.caioclimates.show_hud",
                    keyName
            ).mergeStyle(TextFormatting.GREEN);

            mc.player.sendStatusMessage(message, true);

            hasShownHint = true;
        }

        // Toggle HUD visibility.
        while (SHOW_HUD.isPressed()) {
            showHUD = !showHUD;
        }
    }
}
