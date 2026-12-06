package com.normalorg.bandw.item;

import com.normalorg.bandw.Defiance;
import com.normalorg.bandw.entity.effect.ModEffects;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Formatting;
import net.minecraft.item.BowItem;
import net.minecraft.text.Text;
import java.util.List;

public class KyperiteBow extends BowItem {
    public KyperiteBow(Settings settings) {
        super(settings);
    };
    @Override
    protected void shoot(LivingEntity shooter, ProjectileEntity projectile, int index, float speed, float divergence, float yaw, LivingEntity target){
        super.shoot(shooter, projectile, index, speed, divergence, yaw, target);
        if (shooter.getWorld() instanceof ServerWorld) {
            if (target != null && target instanceof LivingEntity) {
                // Apply Crystal Infestation effect to the target
                boolean success=target.addStatusEffect(new StatusEffectInstance(ModEffects.CRYSTAL_INFESTATION, 200, 1));
                if (!success){
                    Defiance.LOGGER.info("Failed to apply effect 'bandw:crystal_infestation' to entity, ignoring and continuing");
                };
            };
        };
    };
    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.translatable("itemTooltip.bandw.kyperite_bow").formatted(Formatting.LIGHT_PURPLE,Formatting.ITALIC));
        tooltip.add(Text.translatable("itemTooltip.bandw.kyperite_bow_L2").formatted(Formatting.LIGHT_PURPLE,Formatting.ITALIC));
        super.appendTooltip(stack, context, tooltip, type);
    };
};