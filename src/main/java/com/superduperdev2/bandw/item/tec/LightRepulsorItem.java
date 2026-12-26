package com.superduperdev2.bandw.item.tec;

//h
import com.superduperdev2.bandw.sound.ModSounds;
import net.minecraft.sound.SoundCategory;
import net.minecraft.item.BowItem;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.util.Formatting;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.text.Text;
import java.util.List;

public class LightRepulsorItem extends BowItem {
    public LightRepulsorItem(Settings settings) {
        super(settings);
    };
    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand){
        return super.use(world, user, hand);
    };
    @Override
    public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks){
        super.usageTick(world, user, stack, remainingUseTicks);
    };
    @Override
    public boolean onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks){
        world.playSound(null, user.getX(), user.getY(), user.getZ(), ModSounds.LIGHT_REPULSOR_FIRE, SoundCategory.PLAYERS, 1.0F, 1.0F);
        return super.onStoppedUsing(stack, world, user, remainingUseTicks);
    };
    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type){
        tooltip.add(Text.translatable("itemTooltip.bandw.light_repulsor_L1").formatted(Formatting.LIGHT_PURPLE));
        tooltip.add(Text.translatable("itemTooltip.bandw.light_repulsor_L2").formatted(Formatting.LIGHT_PURPLE));
        tooltip.add(Text.translatable("itemTooltip.bandw.light_repulsor_L3").formatted(Formatting.GOLD));
        super.appendTooltip(stack, context, tooltip, type);
    };
};
