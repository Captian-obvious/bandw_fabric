package com.superduperdev2.bandw.entity.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;

public class HalfshadePoisoningStatusEffect extends StatusEffect {
    public HalfshadePoisoningStatusEffect(StatusEffectCategory category, int color) {
        super(category,color);
    };
    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        int interval = 50 >> amplifier;
        if (interval <= 0) {
            interval = 1;
        };
        return duration % interval == 0;
    };
    @Override
    public boolean applyUpdateEffect(ServerWorld world,LivingEntity entity, int amplifier) {
        if (entity instanceof LivingEntity){
            DamageSource damageSource=new DamageSource(world.getRegistryManager().getOrThrow(RegistryKeys.DAMAGE_TYPE).getEntry(DamageTypes.MAGIC.getValue()).get());
            entity.timeUntilRegen = 0;
            entity.damage(world,damageSource,1.0F);
        };
        return super.applyUpdateEffect(world,entity,amplifier);
    };
};