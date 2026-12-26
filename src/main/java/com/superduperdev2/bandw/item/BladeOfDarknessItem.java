package com.superduperdev2.bandw.item;

import com.superduperdev2.bandw.Defiance;
import com.superduperdev2.bandw.entity.effect.ModEffects;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ToolMaterial;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;

public class BladeOfDarknessItem extends SwordItemWithEffect {
    public BladeOfDarknessItem(ToolMaterial material,int attackDamage,float attackSpeed,Settings settings){
        super(material,attackDamage,attackSpeed,settings);
    };
    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker){
        if (!target.getWorld().isClient){
            if (target!=null && attacker!=null){
                StatusEffectInstance instance = new StatusEffectInstance(ModEffects.DARKENING,200,1,false,true,true);
                boolean success=target.addStatusEffect(instance);
                if (!success){
                    Defiance.LOGGER.info("Failed to apply effect 'bandw:darkening' to entity, ignoring and continuing");
                };
            }else{
                Defiance.LOGGER.info("ERROR: target and attacker must not be null!");
            };
        };
        return super.postHit(stack,target,attacker);
    };
};