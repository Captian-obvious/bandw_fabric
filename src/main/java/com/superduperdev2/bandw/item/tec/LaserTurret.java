package com.superduperdev2.bandw.item.tec;

//h
import com.superduperdev2.bandw.entity.LaserTurretEntity;
import com.superduperdev2.bandw.entity.ModEntities;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.ActionResult;

public class LaserTurret extends Item {
    public LaserTurret(Settings settings){
        super(settings);
    };
    public ActionResult useOnBlock(ItemUsageContext context){
        if (!context.getWorld().isClient()){
            ServerWorld world=(ServerWorld) context.getWorld();
            Vec3d pos=context.getHitPos();
            // Item stack
            ItemStack stack=context.getStack();
            //PLACEHOLDER ENTITY
            LaserTurretEntity entity=new LaserTurretEntity(ModEntities.LASER_TURRET,world);
            entity.refreshPositionAfterTeleport(pos);
            world.spawnEntity(entity);
            // Decrement the stack
            if (!(context.getPlayer() instanceof ServerPlayerEntity serverPlayer && serverPlayer.isCreative())) { 
                stack.decrement(1);
            };
        };
        return ActionResult.SUCCESS;
    };
};