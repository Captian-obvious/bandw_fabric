package com.normalorg.bandw.mixin;

import com.normalorg.bandw.item.ItemWithKillEffect;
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
    @Inject(method = "damage", at = @At("HEAD"))
    private void onDamage(ServerWorld world,DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if ((Object)this instanceof LivingEntity target && !target.getWorld().isClient) {
            float resultingHealth = target.getHealth() - amount;
            if (resultingHealth <= 0.0F && source.getAttacker() instanceof PlayerEntity attacker && !hasKillEffectFired) {
                ItemStack used = attacker.getMainHandStack();
                ItemStack item = !(used.getItem() instanceof ItemWithKillEffect) ? attacker.getOffHandStack() : used;
                if(item.getItem() instanceof ItemWithKillEffect effectItem) {
                    hasKillEffectFired=true;
                    effectItem.onKill(target, attacker);
                } else if (!(item.getItem() instanceof ItemWithKillEffect)) {
                    for (ItemStack stack : attacker.getInventory().main) {
                        if (stack.getItem() instanceof ItemWithKillEffect effectItem && effectItem.canUseWhenNotInMainHand) {
                            if (effectItem.canUseWhenNotInMainHand) {
                                hasKillEffectFired=true;
                                effectItem.onKill(target, attacker);
                                break;
                            };
                        };
                    };
                };
                if (hasKillEffectFired){
                    hasKillEffectFired=false;
                    cir.cancel();
                };
            };
        };
    };
};