package com.superduperdev2.bandw.entity.effect;

import com.superduperdev2.bandw.world.ModDimensions;
import com.superduperdev2.bandw.logic.corruption.CorruptionManager;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public class CorruptionStatusEffect extends StatusEffect {
    public CorruptionStatusEffect(StatusEffectCategory category, int color) {
        super(category,color);
    };
    // Override methods to define the custom effect behavior
    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        int interval = 60 >> amplifier;
        if (interval <= 0) {
            interval = 1;
        };
        return duration % interval == 0;
    };
    @Override
    public boolean applyUpdateEffect(ServerWorld world,LivingEntity entity, int amplifier) {
        if (entity instanceof LivingEntity){
            LivingEntity livingEntity=(LivingEntity) entity;
            BlockPos entityPos=livingEntity.getBlockPos();
            int range=2+amplifier;
            if (world.getRegistryKey()!=ModDimensions.THE_VOID){
                CorruptionManager.corruptArea(world,entityPos,range);
            };
        };
        return super.applyUpdateEffect(world,entity, amplifier);
    };
};