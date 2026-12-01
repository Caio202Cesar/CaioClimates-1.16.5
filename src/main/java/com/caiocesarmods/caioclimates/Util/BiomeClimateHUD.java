package com.caiocesarmods.caioclimates.Util;

import com.caiocesarmods.caioclimates.Climate.ClimateSetup;
import com.caiocesarmods.caioclimates.Climate.ClimateType;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.player.ClientPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.Locale;

public class BiomeClimateHUD {

    @SubscribeEvent
    public static void onRenderGameOverlay(RenderGameOverlayEvent.Text event) {
        Minecraft mc = Minecraft.getInstance();
        ClientPlayerEntity player = mc.player;

        if (player == null) return;

        World world = player.world;
        long dayTime = world.getDayTime();
        BlockPos pos = player.getPosition();
        Biome biome = world.getBiome(pos);

        String season = Season.getSeason(dayTime);

        String subSeason = String.valueOf(SeasonalPhase.getPhase(dayTime));

        ClimateType climateType = ClimateSetup.getClimateType(biome, pos, world);

        String climateName = climateType == null
                ? translate("climate_type.unknown")
                : translate(climateType.getTranslationKey());

        SummerHeat summerHeat = SummerHeat.fromTemperature(
                SummerHeatHelper.get(world, pos)
        );

        Biome.RainType rainType = biome.getPrecipitation();

        float baseTemp = biome.getTemperature(pos);
        float downfall = biome.getDownfall();

        int zone = HardinessZones.getZone(world, pos);

        int lineHeight = 10;
        int margin = 60;

        int screenHeight = mc.getMainWindow().getScaledHeight();

        // Two lines, starting from the bottom.
        int y = screenHeight - margin - (lineHeight * 2);

        assert climateType != null;
        drawText(mc, event, translate("hud.biome_climate") + ": " +
                translate(climateType.getTranslationKey()), 10, y);
        y += lineHeight;

        drawText(mc, event, translate("hud.summer_heat") + ": " +
                translate(summerHeat.getTranslationKey()), 10, y);
        y += lineHeight;

        drawText(mc, event, translate("hud.biome_temperature") + ": " +
                String.format(Locale.ROOT, "%.2f", baseTemp), 10, y);
        y += lineHeight;

        drawText(mc, event, translate("hud.downfall") + ": " +
                String.format(Locale.ROOT, "%.2f", downfall), 10, y);
        y += lineHeight;

        drawText(mc, event, translate("hud.rain_type") + ": " +
                translate("rain_type." + rainType.name().toLowerCase(Locale.ROOT)), 10, y);
        y += lineHeight;

        drawText(mc, event, translate("hud.global_season") + ": " +
                translate("season." + season.toLowerCase(Locale.ROOT)), 10, y);
        y += lineHeight;

        drawText(mc, event, translate("hud.seasonal_phase") + ": " +
                translate("seasonal_phase." + subSeason.toLowerCase(Locale.ROOT)), 10, y);
        y += lineHeight;

        drawText(mc, event, translate("hud.hardiness_zone") + ": " + zone, 10, y);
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
