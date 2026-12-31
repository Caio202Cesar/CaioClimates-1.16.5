package com.caiocesarmods.caioclimates.effect.EffectEvents;

import com.caiocesarmods.caioclimates.CaioClimates;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Climate.Seasons.Season;
import com.caiocesarmods.caioclimates.Climate.Seasons.SeasonalPhase;
import com.caiocesarmods.caioclimates.effect.ModEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.potion.Effect;
import net.minecraft.potion.EffectInstance;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CaioClimates.MOD_ID)
public class SummerTemperatureEvents {

    private static void applyClimateEffect(PlayerEntity player, Effect effect, int duration, int amplifier) {
        EffectInstance current = player.getActivePotionEffect(effect);

        // Don't overwrite an existing thermal effect.
        if (current != null) {
            return;
        }

        player.addPotionEffect(new EffectInstance(effect, duration, amplifier));
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        PlayerEntity player = event.player;

        if (player.world.isRemote) {
            return;
        }

        World world = player.world;
        BlockPos pos = player.getPosition();

        Biome biome = world.getBiome(pos);
        float temp = biome.getTemperature(pos);

        String season = String.valueOf(Season.getSeason(world.getDayTime()));
        String phase = String.valueOf(SeasonalPhase.getPhase(world.getDayTime()));

        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));
        long time = world.getDayTime() % 24000L;
        boolean hottestPartOfDay = time >= 5000 && time <= 11000;

        if (season.equals("SUMMER")) {
            /// ICY
            if (heat == SummerHeat.ICY) {
                if (hottestPartOfDay) {
                    applyClimateEffect(player,
                            ModEffects.COLD.get(),
                            320,   // duration in ticks
                            1      // amplifier (Cold II)
                    );
                } else {
                    player.addPotionEffect(new EffectInstance(
                            ModEffects.COLD.get(),
                            320,   // duration in ticks
                            2      // amplifier (Cold III)
                    ));
                }
            }

            /// TUNDRA_COLD
            if (heat == SummerHeat.TUNDRA_COLD) {
                if (hottestPartOfDay) {
                    player.addPotionEffect(new EffectInstance(
                            ModEffects.COLD.get(),
                            320,   // duration in ticks
                            0      // amplifier (Cold I)
                    ));
                } else {
                    player.addPotionEffect(new EffectInstance(
                            ModEffects.COLD.get(),
                            320,   // duration in ticks
                            1      // amplifier (Cold II)
                    ));
                }
            }

            /// COOLER
            if (heat == SummerHeat.COOLER) {
                if (!hottestPartOfDay) {
                    player.addPotionEffect(new EffectInstance(
                            ModEffects.COLD.get(),
                            120,   // duration in ticks
                            0      // amplifier (Cold I)
                    ));
                }
            }

            /// MILD
            if (heat == SummerHeat.MILD) {
                if (!hottestPartOfDay) {
                    player.addPotionEffect(new EffectInstance(
                            ModEffects.COLD.get(),
                            80,   // duration in ticks
                            0      // amplifier (Cold I)
                    ));
                }
            }

            /// WARM
            if (heat == SummerHeat.WARM) {
                if (hottestPartOfDay) {
                    player.addPotionEffect(new EffectInstance(
                            ModEffects.HOT.get(),
                            210,   // duration in ticks
                            0      // amplifier (Hot I)
                    ));
                }
            }

            /// HOT
            if (heat == SummerHeat.HOT) {
                if (hottestPartOfDay) {
                    applyClimateEffect(player,
                            ModEffects.HOT.get(),
                            320,   // duration in ticks
                            1      // amplifier (Hot II)
                    );
                }  else {
                    applyClimateEffect(player,
                            ModEffects.HOT.get(),
                            210,   // duration in ticks
                            0      // amplifier (Hot I)
                    );
                }
            }

            /// VERY HOT
            if (heat == SummerHeat.VERY_HOT) {
                if (hottestPartOfDay) {
                    applyClimateEffect(player,
                            ModEffects.HOT.get(),
                            420,   // duration in ticks
                            2      // amplifier (Hot III)
                    );
                } else {
                    applyClimateEffect(player,
                            ModEffects.HOT.get(),
                            210,   // duration in ticks
                            1      // amplifier (Hot II)
                    );
                }
            }

            /// SCHORCHING
            if (heat == SummerHeat.SCORCHING) {
                if (hottestPartOfDay) {
                    player.addPotionEffect(new EffectInstance(
                            ModEffects.HOT.get(),
                            680,   // duration in ticks
                            2      // amplifier (Hot III)
                    ));
                } else {
                    player.addPotionEffect(new EffectInstance(
                            ModEffects.HOT.get(),
                            430,   // duration in ticks
                            1      // amplifier (Hot II)
                    ));
                }
            }

            /// UNBEARABLE
            if (heat == SummerHeat.UNBEARABLE) {
                player.addPotionEffect(new EffectInstance(
                        ModEffects.HOT.get(),
                        1000,   // duration in ticks
                        2      // amplifier (Hot III)
                ));
            }
        }
    }
}
