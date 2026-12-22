package com.superduperdev2.bandw.entity.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;

public class FracturedWeaknessStatusEffect extends StatusEffect {
    public FracturedWeaknessStatusEffect(StatusEffectCategory category, int color) {
        super(category,color);
    };
    // Override methods to define the custom effect behavior
    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    };
    @Override
    public boolean applyUpdateEffect(ServerWorld world,LivingEntity entity, int amplifier) {
        if (entity instanceof LivingEntity){
            // effect soon
        };
        return super.applyUpdateEffect(world,entity,amplifier);
    };
};