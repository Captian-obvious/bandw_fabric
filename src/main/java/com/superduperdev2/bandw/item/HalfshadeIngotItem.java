package com.superduperdev2.bandw.item;

import com.superduperdev2.bandw.Defiance;
import com.superduperdev2.bandw.entity.effect.ModEffects;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Item;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class HalfshadeIngotItem extends Item {
    int effectDelay=5;
    int effectAcc=0;
    public HalfshadeIngotItem(Settings settings){
        super(settings);
    };
    @Override
    public void inventoryTick(ItemStack stack,World world,Entity entity,int slot,boolean selected) {
        if (!world.isClient()){
            if (entity instanceof LivingEntity && selected){
                effectAcc+=1;
                LivingEntity livingEntity=(LivingEntity) entity;
                if (!livingEntity.hasStatusEffect(ModEffects.HALFSHADE_POISONING)){
                    StatusEffectInstance instance = new StatusEffectInstance(ModEffects.HALFSHADE_POISONING,100,0,false,true,true);
                    boolean success=livingEntity.addStatusEffect(instance);
                    if (!success){
                        Defiance.LOGGER.info("Failed to apply effect 'bandw:halfshade_poisoning' to entity, ignoring and continuing");
                    };
                    effectAcc=0;
                };
            };
        };
        super.inventoryTick(stack, world, entity, slot, selected);
    };
};