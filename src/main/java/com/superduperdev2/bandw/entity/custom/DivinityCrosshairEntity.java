package com.superduperdev2.bandw.entity.custom;

import com.superduperdev2.bandw.entity.damage.ModDamageSources;

import net.minecraft.entity.AnimationState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
//import net.minecraft.particle.ParticleTypes;
import com.superduperdev2.bandw.particle.ModParticles;
import com.superduperdev2.bandw.sound.ModSounds;

import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class DivinityCrosshairEntity extends HostileEntity { //this is odd but, lets us do things like spam damage
    private int despawnTime=100;
    private int despawnDelay=despawnTime-40;
    private int attackDelay=20;
    private LivingEntity target;
    public final AnimationState spawnAnimationState = new AnimationState();
    public final AnimationState despawnAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
    public boolean isSpawning = true;
    public boolean hasAttacked = false;
    public boolean isDespawning = false;
    public DivinityCrosshairEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
        this.setNoGravity(true);
        this.setNoDrag(true);
        this.setInvulnerable(true);
    };
    public static DefaultAttributeContainer.Builder createDivinityCrosshairAttributes() {
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.MAX_HEALTH, 40.0D)
            .add(EntityAttributes.MOVEMENT_SPEED, 0.0D)
            .add(EntityAttributes.KNOCKBACK_RESISTANCE, 1.0D);
    };
    public void setAttackTarget(LivingEntity target) {
        this.target = target;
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
        World world = this.getWorld();
        boolean isClient = world.isClient();
        if (!isClient && this.target != null && this.target.isAlive()) {
            this.target.setYaw(0.0F);
            this.target.setPitch(0.0F);
            this.target.setHeadYaw(0.0F);
            this.target.setJumping(false);
            this.target.setVelocity(0.0D, 0.0D, 0.0D);
            this.target.setNoGravity(true);
            this.target.setNoDrag(true);
            this.target.setSneaking(false);
            this.target.setSwimming(false);
            this.target.setPosition(Vec3d.ofBottomCenter(this.getBlockPos()));
            this.target.setMovementSpeed(0.0F);
        };
        if (age==1 && this.isSpawning) {
            this.spawnAnimationState.start(age);
            this.playSound(ModSounds.PURE_DIVINITY_CHARGEUP);
        } else if (age>=this.attackDelay && age<this.despawnDelay) {
            if (!this.hasAttacked) {
                this.spawnAnimationState.stop();
                this.isSpawning = false;
                this.isDespawning = false;
                this.hasAttacked = true;
                this.attackAnimationState.start(age);
                this.playSound(ModSounds.PURE_DIVINITY_FIRE);
            }
            if (!isClient) {
                ServerWorld serverWorld = (ServerWorld) this.getWorld();
                DamageSource damageSource=new DamageSource(serverWorld.getRegistryManager().getOrThrow(RegistryKeys.DAMAGE_TYPE).getEntry(ModDamageSources.PURE_DIVINITY_STRIKE.getValue()).get());
                for (LivingEntity entity :  serverWorld.getEntitiesByClass(
                    LivingEntity.class,
                    this.getBoundingBox().expand(0.5d),
                    entity -> entity.isAlive() && entity != this
                )) {
                    entity.timeUntilRegen = 0;
                    entity.damage(
                        serverWorld,
                        damageSource,
                        entity.getMaxHealth()
                    );
                };
                serverWorld.spawnParticles(
                    ModParticles.DIVINITY_GLOW,
                    this.getX(),
                    this.getY()+1.5D,
                    this.getZ(),
                    1,
                    0.0D,
                    0.0D,
                    0.0D,
                    0.0D
                );
            };
        } else if (age>=this.despawnDelay && age<this.despawnTime && !this.isDespawning) {
            this.spawnAnimationState.stop();
            this.attackAnimationState.stop();
            this.isSpawning = false;
            this.hasAttacked = false;
            this.isDespawning = true;
            this.despawnAnimationState.start(age);
        } else if (age>=this.despawnTime) {
            this.discard();
        };
    };
};