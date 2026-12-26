package com.superduperdev2.bandw.item;

import com.superduperdev2.bandw.Defiance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Item;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.util.Formatting;
import net.minecraft.text.Text;
import java.util.List;

public class MarkOfTheGuardianItem extends Item {
    int effectDelay=5;
    int effectAcc=0;
    public MarkOfTheGuardianItem(Settings settings){
        super(settings);
    };
    @Override
    public void inventoryTick(ItemStack stack,World world,Entity entity,int slot,boolean selected) {
        if (!world.isClient()){
            if (entity instanceof LivingEntity){
                effectAcc+=1;
                LivingEntity livingEntity=(LivingEntity) entity;
                if (!livingEntity.hasStatusEffect(StatusEffects.RESISTANCE)){
                    StatusEffectInstance instance = new StatusEffectInstance(StatusEffects.RESISTANCE,100,5,false,true,true);
                    boolean success=livingEntity.addStatusEffect(instance);
                    if (!success){
                        Defiance.LOGGER.info("Failed to apply effect 'minecraft:resistance' to entity, ignoring and continuing");
                    };
                    effectAcc=0;
                };
            };
        };
        super.inventoryTick(stack,world,entity,slot,selected);
    };
    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.translatable("itemTooltip.bandw.guardian_mark").formatted(Formatting.GOLD));
        tooltip.add(Text.translatable("itemTooltip.bandw.guardian_mark_L2").formatted(Formatting.GOLD));
        super.appendTooltip(stack, context, tooltip, type);
    };
};