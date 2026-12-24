package com.superduperdev2.bandw.entity.custom;

import net.minecraft.entity.AnimationState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

public class DivinityCrosshairEntity extends HostileEntity { //this is odd but, lets us do things like spam damage
    public final AnimationState spawnAnimationState = new AnimationState();
    public final AnimationState despawnAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
    private int despawnTime=160;
    public boolean isSpawning = true;
    public boolean hasAttacked = false;
    public boolean isDespawning = false;
    private int attackDelay=20;
    private LivingEntity target;
    private DamageSource attackDamageSource;
    public DivinityCrosshairEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
        this.setNoGravity(true);
        this.setNoDrag(true);
    };
    public static DefaultAttributeContainer.Builder createDivinityCrosshairAttributes() {
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.MAX_HEALTH, 40.0D)
            .add(EntityAttributes.MOVEMENT_SPEED, 0.0D)
            .add(EntityAttributes.KNOCKBACK_RESISTANCE, 1.0D);
    };

    public void setAttackTarget(LivingEntity target, DamageSource source) {
        this.target = target;
        this.attackDamageSource = source;
    };
    @Override
    protected boolean isDisallowedInPeaceful() {
        return false;
    };
    @Override
    public boolean isPushable() {
        return false;
    };
    @Override
    public boolean isCollidable() {
        return false;
    };
    @Override
    public void pushAwayFrom(Entity entity) {
    };
    @Override
    public void tick() {
        super.tick();
        if (!this.getWorld().isClient() && this.target != null && this.target.isAlive()) {
            // Freeze the target's movement and rotation
            this.target.setYaw(0.0F);
            this.target.setPitch(0.0F);
            this.target.setHeadYaw(0.0F);
            this.target.setJumping(false);
            this.target.setVelocity(0.0D, 0.0D, 0.0D);
            this.target.setNoGravity(true);
            this.target.setNoDrag(true);
            this.target.setSneaking(false);
            this.target.setSwimming(false);
            this.target.setPosition(this.getBlockX(), this.getBlockY(), this.getBlockZ());
            this.target.setMovementSpeed(0.0F);
        };
        if (age==1 && this.isSpawning) {
            this.spawnAnimationState.start(age);
        }
        if (age==this.despawnTime-100) {
            this.spawnAnimationState.stop();
            this.isSpawning = false;
            this.hasAttacked = false;
            this.isDespawning = true;
            this.despawnAnimationState.start(age);
        }
        if (age>=this.despawnTime) {
            this.discard();
        }
        if (age>=this.attackDelay && !this.isDespawning) {
            if (!this.hasAttacked) {
                this.spawnAnimationState.stop();
                this.isSpawning = false;
                this.isDespawning = false;
                this.hasAttacked = true;
                this.attackAnimationState.start(age);
            }
            if (!this.getWorld().isClient() && this.target != null && this.target.isAlive()) {
                this.target.damage(
                    (ServerWorld) this.getWorld(),
                    this.attackDamageSource,
                    this.target.getMaxHealth()
                );
            };
        };
    };
};