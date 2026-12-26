package com.superduperdev2.bandw.item;

import com.superduperdev2.bandw.Defiance;
import com.superduperdev2.bandw.entity.effect.ModEffects;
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

public class MarkOfTheBanishedItem extends Item {
    int effectDelay=5;
    int effectAcc=0;
    public MarkOfTheBanishedItem(Settings settings){
        super(settings);
    };
    @Override
    public void inventoryTick(ItemStack stack,World world,Entity entity,int slot,boolean selected) {
        if (!world.isClient()){
            if (entity instanceof LivingEntity && selected){
                effectAcc+=1;
                if (effectAcc >= effectDelay){
                    LivingEntity livingEntity=(LivingEntity) entity;
                    if (!livingEntity.hasStatusEffect(ModEffects.DARKENING)){
                        StatusEffectInstance instance = new StatusEffectInstance(ModEffects.DARKENING,100,0,false,true,true);
                        boolean success=livingEntity.addStatusEffect(instance);
                        if (!success){
                            Defiance.LOGGER.info("Failed to apply effect 'bandw:darkening' to entity, ignoring and continuing");
                        };
                        effectAcc=0;
                    };
                };
            };
        };
        super.inventoryTick(stack, world, entity, slot, selected); // Call the super method to retain default behavior
    };
    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.translatable("itemTooltip.bandw.banished_mark").formatted(Formatting.RED));
        tooltip.add(Text.translatable("itemTooltip.bandw.banished_mark_L2").formatted(Formatting.RED));
        super.appendTooltip(stack, context, tooltip, type);
    };
};