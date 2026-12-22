package com.superduperdev2.bandw.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.world.World;

public class DarkEndermanEntity extends EndermanEntity {
    public DarkEndermanEntity(EntityType<? extends DarkEndermanEntity> entityType, World world) {
        super(entityType, world);
    };
};