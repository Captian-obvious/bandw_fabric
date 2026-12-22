package com.superduperdev2.bandw.item;

import com.superduperdev2.bandw.Defiance;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;

public class SwordItemWithEffect extends SwordItem {
    public int attack_damage;
    public SwordItemWithEffect(ToolMaterial material,int attackDamage,float attackSpeed,Settings settings){
        super(material,attackDamage,attackSpeed,settings);
        attack_damage=attackDamage;
    };
    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker){
        if (!target.getWorld().isClient){
            float targetHealth=target.getHealth();
            if (targetHealth<attack_damage){
                weaponEffect(stack,target,attacker);
            };
        };
        return super.postHit(stack,target,attacker);
    };
    public void weaponEffect(ItemStack stack, LivingEntity target, LivingEntity attacker){
        Defiance.LOGGER.info("Method must be overridden");
    };
};