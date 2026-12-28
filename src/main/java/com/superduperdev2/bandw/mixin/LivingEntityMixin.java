package com.superduperdev2.bandw.mixin;

import com.superduperdev2.bandw.item.ItemWithKillEffect;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin{
    @Unique
    private boolean hasKillEffectFired=false;
    @Inject(method = "damage", at = @At("HEAD"), cancellable = true)
    private void onDamage(ServerWorld world,DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if ((Object)this instanceof LivingEntity target && !target.getWorld().isClient) {
            float resultingHealth = target.getHealth() - amount;
            if (resultingHealth <= 0.0F && source.getAttacker() instanceof PlayerEntity attacker && !hasKillEffectFired) {
                ItemStack item = attacker.getMainHandStack();
                if (!(item.getItem() instanceof ItemWithKillEffect)) {
                    item = attacker.getOffHandStack();
                };
                if (item.getItem() instanceof ItemWithKillEffect effect) {
                    hasKillEffectFired = true;
                    try {
                        effect.onKill(target, attacker);
                        cir.setReturnValue(false);
                    } finally {
                        hasKillEffectFired = false;
                    };
                } else {
                    for (ItemStack stack : attacker.getInventory().main) {
                        if (stack.getItem() instanceof ItemWithKillEffect effect
                                && effect.canUseWhenNotInMainHand()) {
                            hasKillEffectFired = true;
                            try {
                                effect.onKill(target, attacker);
                                cir.setReturnValue(false);
                            } finally {
                                hasKillEffectFired = false;
                            };
                            break;
                        };
                    };
                };
            };
        };
    };
};