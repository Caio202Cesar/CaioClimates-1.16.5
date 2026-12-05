package com.caiocesarmods.caioclimates.effect.ClimateEffects;

import com.caiocesarmods.caioclimates.effect.ModDamageSources;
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

public class HypothermiaEffect extends Effect {
    public HypothermiaEffect(EffectType typeIn, int liquidColorIn) {
        super(EffectType.HARMFUL, 0x475766);
    }

    @Override
    public void performEffect(LivingEntity entity, int amplifier) {
        if ((entity instanceof PlayerEntity)) {

            World world = entity.world;

            if (!world.isRemote) {
                ((ServerWorld) world).spawnParticle(
                        ParticleTypes.CLOUD,
                        entity.getPosX(),
                        entity.getPosY() + 1.6,
                        entity.getPosZ(),
                        3,
                        0.08,
                        0.02,
                        0.08,
                        0.01
                );
            }

            entity.attackEntityFrom(ModDamageSources.HYPOTHERMIA, 1.0F);
        }
    }

    @Override
    public boolean isReady(int duration, int amplifier) {
        int interval = 100 >> amplifier;

        // Hypothermia I: every 5 seconds
        // Hypothermia II: every 2.5 seconds
        // Hypothermia III: every 1.25 seconds
        return duration % interval == 0;
    }
}
