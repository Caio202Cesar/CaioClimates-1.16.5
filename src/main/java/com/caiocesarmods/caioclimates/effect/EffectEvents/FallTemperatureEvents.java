package com.caiocesarmods.caioclimates.effect.EffectEvents;

import com.caiocesarmods.caioclimates.CaioClimates;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Climate.Seasons.Season;
import com.caiocesarmods.caioclimates.Climate.Seasons.SeasonalPhase;
import com.caiocesarmods.caioclimates.effect.ModEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.potion.EffectInstance;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CaioClimates.MOD_ID)

//Decreases with sub-season advance
public class FallTemperatureEvents {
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

        if (season.equals("FALL")) {
            ///For EQUATORIAL BIOMES
            if (temp >= 0.95F) {
                //Very hot summer biomes
                if (heat == SummerHeat.VERY_HOT) {
                    if (phase.equals("EARLY_FALL") || phase.equals("MID_FALL")) {
                        if (hottestPartOfDay) {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.HOT.get(),
                                    200,   // duration in ticks
                                    2      // amplifier (Hot III)
                            ));
                        } else {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.HOT.get(),
                                    120,   // duration in ticks
                                    1      // amplifier (Hot II)
                            ));
                        }
                    } else if (phase.equals("LATE_FALL")) {
                        if (hottestPartOfDay) {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.HOT.get(),
                                    180,   // duration in ticks
                                    1      // amplifier (Hot II)
                            ));
                        } else {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.HOT.get(),
                                    100,   // duration in ticks
                                    0      // amplifier (Hot I)
                            ));
                        }
                    }
                }

                //Hot summer biomes
                else if (heat == SummerHeat.HOT) {
                    if (phase.equals("EARLY_FALL")) {
                        if (hottestPartOfDay) {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.HOT.get(),
                                    200,   // duration in ticks
                                    1      // amplifier (Hot II)
                            ));
                        } else {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.HOT.get(),
                                    110,   // duration in ticks
                                    0      // amplifier (Hot I)
                            ));
                        }
                    } else if (phase.equals("MID_FALL") && hottestPartOfDay) {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.HOT.get(),
                                    180,   // duration in ticks
                                    0      // amplifier (Hot I)
                            ));
                    } else if (phase.equals("LATE_FALL") && hottestPartOfDay) {
                        player.addPotionEffect(new EffectInstance(
                                ModEffects.HOT.get(),
                                100,   // duration in ticks
                                0      // amplifier (Hot I)
                        ));
                    }
                }
            }

            /// For MARGINAL TROPICAL BIOMES
            if (temp <= 0.94F) {
                //Very hot summer biomes
                if (heat == SummerHeat.VERY_HOT) {
                    if (phase.equals("EARLY_FALL")) {
                        if (hottestPartOfDay) {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.HOT.get(),
                                    200,   // duration in ticks
                                    2      // amplifier (Hot III)
                            ));
                        } else {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.HOT.get(),
                                    120,   // duration in ticks
                                    1      // amplifier (Hot II)
                            ));
                        }
                    } else if (phase.equals("MID_FALL")) {
                        if (hottestPartOfDay) {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.HOT.get(),
                                    150,   // duration in ticks
                                    1      // amplifier (Hot II)
                            ));
                        }

                    } else if (phase.equals("LATE_FALL")) {
                        if (hottestPartOfDay) {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.HOT.get(),
                                    80,   // duration in ticks
                                    0      // amplifier (Hot I)
                            ));
                        }
                    }
                }
                //Hot summer biomes
                else if (heat == SummerHeat.HOT) {
                    if (phase.equals("EARLY_FALL")) {
                        if (hottestPartOfDay) {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.HOT.get(),
                                    180,   // duration in ticks
                                    1      // amplifier (Hot II)
                            ));
                        } else {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.HOT.get(),
                                    90,   // duration in ticks
                                    0      // amplifier (Hot I)
                            ));
                        }
                    } else if (phase.equals("MID_FALL")) {
                        if (hottestPartOfDay) {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.HOT.get(),
                                    120,   // duration in ticks
                                    0      // amplifier (Hot I)
                            ));
                        }
                    } else if (phase.equals("LATE_FALL")) {
                        if (!hottestPartOfDay) {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.COLD.get(),
                                    100,   // duration in ticks
                                    0      // amplifier (Cold I)
                            ));
                        }
                    }
                }

                //Warm summer biomes
                else if (heat == SummerHeat.WARM) {
                    if (phase.equals("EARLY_FALL")) {
                        if (!hottestPartOfDay) {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.COLD.get(),
                                    50,   // duration in ticks
                                    0      // amplifier (Cold I)
                            ));
                        }
                    } else if (phase.equals("MID_FALL")) {
                        if (!hottestPartOfDay) {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.COLD.get(),
                                    70,   // duration in ticks
                                    0      // amplifier (Cold I)
                            ));
                        }
                    } else if (phase.equals("LATE_FALL")) {
                        if (!hottestPartOfDay) {
                            player.addPotionEffect(new EffectInstance(
                                    ModEffects.COLD.get(),
                                    100,   // duration in ticks
                                    0      // amplifier (Cold I)
                            ));
                        }
                    }
                }
            }

        /// For SUBTROPICAL BIOMES

        }
    }
}
