package com.superduperdev2.bandw.item;

import com.superduperdev2.bandw.sound.ModSounds;
import com.superduperdev2.bandw.entity.custom.CustomEntities;
import com.superduperdev2.bandw.entity.custom.DivinityCrosshairEntity;
import com.superduperdev2.bandw.entity.damage.ModDamageSources;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.sound.SoundEvents;
import net.minecraft.sound.SoundCategory;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LightningEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Formatting;
import net.minecraft.text.Text;
import java.util.List;

public class PureDivinity extends ItemWithKillEffect {
    private int timeSinceLastSoundPlayed=0;
    private int timeBetweenSoundsTicks=10000;
    public PureDivinity(Settings settings) {
        super(settings);
    };
    @Override
    public void inventoryTick(ItemStack stack,World world,Entity entity,int slot,boolean selected){
        if (!world.isClient() && selected){
            if (entity instanceof LivingEntity livingEntity){
                Vec3d pos=Vec3d.ofBottomCenter(livingEntity.getBlockPos());
                this.timeSinceLastSoundPlayed+=1;
                if (this.timeSinceLastSoundPlayed>this.timeBetweenSoundsTicks){
                    this.timeSinceLastSoundPlayed=0;
                    world.playSound(null,pos.getX(),pos.getY(),pos.getZ(),ModSounds.PURE_DIVINITY_AMBIENCE,SoundCategory.AMBIENT,1.0F,1.0F);
                };
            };
        };
        super.inventoryTick(stack,world,entity,slot,selected);
    };
    @Override
    public void onItemEntityDestroyed(ItemEntity entity){
        World world=entity.getWorld();
        if (!world.isClient() && world instanceof ServerWorld serverWorld){
            Vec3d pos=Vec3d.ofBottomCenter(entity.getBlockPos());
            // dramtic explosion
            float power=15.0F; // starting explosion power
            for (int i=0;i<6;i++){
                LightningEntity bolt=new LightningEntity(EntityType.LIGHTNING_BOLT,world);
                bolt.refreshPositionAfterTeleport(pos);
                world.spawnEntity(bolt);
                //power+=3.0F;
            };
            serverWorld.createExplosion(entity,null,null,pos.getX(),pos.getY(),pos.getZ(),power,true,World.ExplosionSourceType.TNT);
            //power=0.0F;
            world.playSound(null,pos.getX(),pos.getY(),pos.getZ(),SoundEvents.BLOCK_BEACON_DEACTIVATE,SoundCategory.AMBIENT,1.0F,1.0F);
        };
        super.onItemEntityDestroyed(entity);
    };
    
    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type){
        tooltip.add(Text.translatable("itemTooltip.bandw.pure_divinity").formatted(Formatting.GOLD));
        super.appendTooltip(stack, context, tooltip, type);
    };
    @Override 
    public boolean canUseWhenNotInMainHand() {
        return true;
    };
    @Override 
    public void onKill(LivingEntity target, LivingEntity attacker) {
        if (attacker.getWorld() instanceof ServerWorld world) {
            target.setHealth(target.getMaxHealth());
            DamageSource damageSource=new DamageSource(world.getRegistryManager().getOrThrow(RegistryKeys.DAMAGE_TYPE).getEntry(ModDamageSources.PURE_DIVINITY_STRIKE.getValue()).get());
            BlockPos pos=target.getBlockPos();
            DivinityCrosshairEntity bolt=new DivinityCrosshairEntity(CustomEntities.DIVINITY_CROSSHAIR,world);
            bolt.refreshPositionAfterTeleport(Vec3d.ofBottomCenter(pos));
            bolt.setInvulnerable(true);
            world.spawnEntity(bolt);
            bolt.setAttackTarget(target, damageSource);
        };
        super.onKill(target, attacker);
    };
};
