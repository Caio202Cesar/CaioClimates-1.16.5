package com.caiocesarmods.caioclimates.effect.ClimateEffects;

import com.caiocesarmods.caioclimates.effect.ModEffects;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particles.ParticleTypes;
import net.minecraft.potion.Effect;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.EffectType;
import net.minecraft.potion.Effects;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;

//Heat-caused discomfort = this is applied in following situations: summers with temperature hot to above, moderate heat sources
public class HotEffect extends Effect {
    public HotEffect(EffectType typeIn, int liquidColorIn) {
        super(EffectType.NEUTRAL, 0xF3CB21);
    }

    private static final String HEAT_EXPOSURE = "heatExposure";

    @Override
    public void performEffect(LivingEntity entity, int amplifier) {
        if ((entity instanceof PlayerEntity)) {

            World world = entity.world;

            if (!world.isRemote && amplifier >= 1) {
                ((ServerWorld) world).spawnParticle(
                        ParticleTypes.FALLING_WATER,
                        entity.getPosX(),
                        entity.getPosY() + 1.6,
                        entity.getPosZ(),
                        2,
                        0.25,
                        0.15,
                        0.25,
                        0.0
                );
            }

            else if (amplifier == 2) {

                entity.addPotionEffect(new EffectInstance(
                        Effects.NAUSEA,
                        23,
                        1
                ));

                entity.addPotionEffect(new EffectInstance(
                        Effects.WEAKNESS,
                        40,
                        amplifier
                ));

                entity.addPotionEffect(new EffectInstance(
                        Effects.MINING_FATIGUE,
                        40,
                        amplifier
                ));

                entity.addPotionEffect(new EffectInstance(
                        Effects.SLOWNESS,
                        40,
                        amplifier
                ));
            }


        }
        if (entity.isPotionActive(ModEffects.HOT.get())) {

            int exposure = entity.getPersistentData().getInt(HEAT_EXPOSURE);

            EffectInstance hot = entity.getActivePotionEffect(ModEffects.HOT.get());

            if (amplifier == 0) {
                exposure++;
            }

            if (amplifier == 1) {
                exposure += 2;
            }

            if (amplifier >= 2) {
                exposure += 3;
            }

            entity.getPersistentData().putInt(HEAT_EXPOSURE, exposure);

            if (exposure >= 110) {

                entity.addPotionEffect(new EffectInstance(
                        ModEffects.HYPOTHERMIA.get(),
                        200,
                        0
                ));

            }


            if (exposure >= 80 && amplifier >= 1) {

                entity.addPotionEffect(new EffectInstance(
                        ModEffects.HYPOTHERMIA.get(),
                        200,
                        1
                ));

            }


            if (exposure >= 50 && amplifier >= 2) {

                entity.addPotionEffect(new EffectInstance(
                        ModEffects.HYPOTHERMIA.get(),
                        200,
                        2
                ));

            }

        }
        else {

            int exposure = entity.getPersistentData()
                    .getInt(HEAT_EXPOSURE);

            if (exposure > 0) {
                entity.getPersistentData()
                        .putInt(HEAT_EXPOSURE, exposure - 1);
            }

        }
    }

    @Override
    public boolean isReady(int duration, int amplifier) {
        return duration % 20 == 0;
    }
}
