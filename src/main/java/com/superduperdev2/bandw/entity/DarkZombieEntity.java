package com.superduperdev2.bandw.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.world.World;

public class DarkZombieEntity extends ZombieEntity {
    public DarkZombieEntity(EntityType<? extends DarkZombieEntity> entityType, World world) {
        super(entityType, world);
    };
};