package com.superduperdev2.bandw.client.particle;

import net.minecraft.client.particle.SpriteBillboardParticle;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.particle.ParticleTextureSheet;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.particle.ParticleFactory;
import net.minecraft.client.particle.Particle;
import net.minecraft.particle.SimpleParticleType;

public class SeveringParticle extends SpriteBillboardParticle {
    protected SeveringParticle(ClientWorld world, double x, double y, double z, SpriteProvider spriteProvider,double velocityX,double velocityY,double velocityZ) {
        super(world, x, y, z, velocityX, velocityY, velocityZ);
        this.setMaxAge(60);
        this.setSpriteForAge(spriteProvider);
        this.red = 1.0F;
        this.green=1.0F;
        this.blue=1.0F;
    }
    @Override
    public ParticleTextureSheet getType() {
        return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
    }

    public static class Factory implements ParticleFactory<SimpleParticleType> {
        private final SpriteProvider spriteProvider;

        public Factory(SpriteProvider spriteProvider) {
            this.spriteProvider = spriteProvider;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
            return new SeveringParticle(world, x, y, z, spriteProvider, velocityX, velocityY, velocityZ);
        }
    }
}