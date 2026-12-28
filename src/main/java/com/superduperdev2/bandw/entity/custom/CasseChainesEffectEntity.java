package com.superduperdev2.bandw.entity.custom;

import com.superduperdev2.bandw.entity.damage.ModDamageSources;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class CasseChainesEffectEntity extends HostileEntity { //this is odd but, lets us do things like spam damage
    private int despawnTime=100;
    private int despawnDelay=despawnTime-40;
    private int attackDelay=25;
    private LivingEntity target;
    public boolean isSpawning = true;
    public boolean hasAttacked = false;
    public boolean isDespawning = false;
    public CasseChainesEffectEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
        this.setNoGravity(true);
        this.setNoDrag(true);
        this.setInvisible(true);
    };
    public static DefaultAttributeContainer.Builder createCasseChainesEffectAttributes() {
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
        if (!isClient) {
            ServerWorld serverWorld = (ServerWorld) this.getWorld();
            double xPos = this.getX();
            double yPos = this.getY()+0.5D;
            double zPos = this.getZ();
            double radius = 1.0D;
            double orbitSpeed = 0.15D;
            double cosFactor = Math.cos(this.age * orbitSpeed);
            double sinFactor = Math.sin(this.age * orbitSpeed);
            double orbitX = xPos + cosFactor * radius;
            double orbitY = yPos;
            double orbitZ = zPos + sinFactor * radius;
            double oppositeX = xPos - cosFactor * radius;
            double oppositeZ = zPos - sinFactor * radius;
            serverWorld.spawnParticles(
                ParticleTypes.SOUL_FIRE_FLAME,
                orbitX,
                orbitY,
                orbitZ,
                5,
                0.0D,
                0.0D,
                0.0D,
                0.0D
            );
            serverWorld.spawnParticles(
                ParticleTypes.SOUL_FIRE_FLAME,
                oppositeX,
                orbitY,
                oppositeZ,
                5,
                0.0D,
                0.0D,
                0.0D,
                0.0D
            );
            serverWorld.spawnParticles(
                ParticleTypes.SOUL,
                xPos,
                yPos,
                zPos,
                10,
                0.0D,
                0.0D,
                0.0D,
                0.5D
            );
            serverWorld.spawnParticles(
                ParticleTypes.SMOKE,
                xPos,
                yPos,
                zPos,
                5,
                0.0D,
                0.0D,
                0.0D,
                0.5D
            );
        }
        if (age>=this.attackDelay && age<this.despawnDelay) {
            if (!isClient) {
                ServerWorld serverWorld = (ServerWorld) this.getWorld();
                DamageSource damageSource=new DamageSource(serverWorld.getRegistryManager().getOrThrow(RegistryKeys.DAMAGE_TYPE).getEntry(ModDamageSources.SEVERING_STRIKE.getValue()).get());
                for (LivingEntity entity :  serverWorld.getEntitiesByClass(
                    LivingEntity.class,
                    this.getBoundingBox().expand(1.0D),
                    entity -> entity.isAlive() && entity != this
                )) {
                    entity.timeUntilRegen = 0;
                    entity.damage(
                        serverWorld,
                        damageSource,
                        entity.getMaxHealth()
                    );
                }
            };
        } else if (age>=this.despawnDelay && age<this.despawnTime && !this.isDespawning) {
            this.isSpawning = false;
            this.hasAttacked = false;
            this.isDespawning = true;
        } else if (age>=this.despawnTime) {
            this.discard();
        };
    };
};