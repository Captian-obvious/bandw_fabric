package com.superduperdev2.bandw.item;

import com.superduperdev2.bandw.Defiance;
import com.superduperdev2.bandw.entity.damage.ModDamageSources;
import net.minecraft.item.ToolMaterial;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class BladeOfInfiniteSorrowItem extends SwordItemWithEffect {
    private ScheduledExecutorService timed_effect_executor;
    public BladeOfInfiniteSorrowItem(ToolMaterial material,int attackDamage,float attackSpeed,Settings settings){
        super(material,attackDamage,attackSpeed,settings);
    };
    @Override
    public void weaponEffect(ItemStack stack, LivingEntity target, LivingEntity attacker){
        if (target!=null && attacker!=null){
            target.setHealth(target.getMaxHealth());
            ServerWorld world=(ServerWorld) target.getWorld();
            if (this.timed_effect_executor != null && !this.timed_effect_executor.isShutdown()) {
                this.timed_effect_executor.shutdown();
            };
            this.timed_effect_executor=Executors.newSingleThreadScheduledExecutor(); // little more safe than a random new thread
            this.timed_effect_executor.schedule(() -> {
                DamageSource damageSource=new DamageSource(world.getRegistryManager().getOrThrow(RegistryKeys.DAMAGE_TYPE).getEntry(ModDamageSources.NONSEVERING_STRIKE.getValue()).get());
                BlockPos pos=target.getBlockPos();
                LightningEntity bolt=new LightningEntity(EntityType.LIGHTNING_BOLT,world);
                bolt.refreshPositionAfterTeleport(Vec3d.ofBottomCenter(pos));
                world.spawnEntity(bolt);
                target.damage(world,damageSource,target.getMaxHealth());
                this.timed_effect_executor.shutdown();
            },(long) 500,TimeUnit.MILLISECONDS);
        }else{
            Defiance.LOGGER.info("ERROR: target and attacker must not be null!");
        };
    };
};
//wcwcc?