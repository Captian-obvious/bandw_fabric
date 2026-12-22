package com.superduperdev2.bandw.item.magic;

import net.minecraft.item.Item;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Formatting;
import net.minecraft.text.Text;
import java.util.List;

public class ScrollItem extends Item {
    public ScrollItem(Settings settings) {
        super(settings);
    };
    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type){
        tooltip.add(Text.translatable("itemTooltip.bandw.scroll").formatted(Formatting.GRAY));
        super.appendTooltip(stack, context, tooltip, type);
    };
};