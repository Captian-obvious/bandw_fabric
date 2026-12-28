package com.superduperdev2.bandw.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

public class WalkerEntity extends PathAwareEntity {
    public class WalkerAttackGoal extends MeleeAttackGoal {
        public WalkerAttackGoal(PathAwareEntity mob, double speed, boolean pauseWhenMobIdle) {
            super(mob, speed, pauseWhenMobIdle);
        }
    };
    public WalkerEntity(EntityType<? extends PathAwareEntity> entityType, World world) {
        super(entityType, world);
    };
    public static DefaultAttributeContainer.Builder createWalkerAttributes() {
        return PathAwareEntity.createMobAttributes()
            .add(EntityAttributes.MAX_HEALTH, 80.0d)
            .add(EntityAttributes.MOVEMENT_SPEED, 0.25d)
            .add(EntityAttributes.ATTACK_DAMAGE, 10.0d);
    };
    @Override
    protected void initGoals() {
        this.goalSelector.add(8, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(8, new LookAroundGoal(this));
        this.initCustomGoals();
    };
    protected void initCustomGoals() {
        this.goalSelector.add(2, new WalkerAttackGoal(this, 1.0, true));
        this.goalSelector.add(7, new WanderAroundFarGoal(this, 1.0));
        this.targetSelector.add(1, new ActiveTargetGoal<PlayerEntity>(this,PlayerEntity.class,10,true,true,null));
        this.targetSelector.add(2, new ActiveTargetGoal<MerchantEntity>(this,MerchantEntity.class,10,true,true,null));
        this.targetSelector.add(3, new ActiveTargetGoal<IronGolemEntity>(this,IronGolemEntity.class,10,true,true,null));
    }
};