package com.caiocesarmods.caioclimates.Util;

import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.player.ClientPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.Locale;

public class BiomeHUDHandler {

    @SubscribeEvent
    public static void onRenderGameOverlay(RenderGameOverlayEvent.Text event) {

        if (event.getType() != RenderGameOverlayEvent.ElementType.ALL)
            return;

        Minecraft mc = Minecraft.getInstance();
        ClientPlayerEntity player = mc.player;

        if (player == null) return;

        World world = player.world;
        long dayTime = world.getDayTime();

        BlockPos pos = player.getPosition();
        Biome biome = world.getBiome(pos);

        String season = Season.getSeason(dayTime);

        String subSeason = String.valueOf(SeasonalPhase.getPhase(dayTime));

        String biomeName = new TranslationTextComponent(
                "biome." + biome.getRegistryName().getNamespace() + "." + biome.getRegistryName().getPath()
        ).getString();

        int y = 10;
        int lineHeight = 12;

        drawText(mc, event, translate("hud.biome") + ": " + biomeName, 10, y);
        y += lineHeight;

        drawText(mc, event, translate("hud.global_season") + ": " +
                translate("season." + season.toLowerCase(Locale.ROOT)), 10, y);
        y += lineHeight;

        drawText(mc, event, translate("hud.seasonal_phase") + ": " +
                translate("seasonal_phase." + subSeason.toLowerCase(Locale.ROOT)), 10, y);
        y += lineHeight;

        drawText(mc, event, translate("hud.day") + ": " + (dayTime / 24000), 10, y);
    }

    private static void drawText(Minecraft mc, RenderGameOverlayEvent.Text event, String text, int x, int y) {
        mc.fontRenderer.drawString(
                event.getMatrixStack(),
                text,
                x,
                y,
                0xFFFFFF
        );
    }

    private static String translate(String key) {
        return new TranslationTextComponent(key).getString();
    }
}
