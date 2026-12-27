package com.superduperdev2.bandw.client.particle;

import net.minecraft.client.particle.AnimatedParticle;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.particle.ParticleTextureSheet;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.particle.ParticleFactory;
import net.minecraft.client.particle.Particle;
import net.minecraft.particle.SimpleParticleType;

public class DivinityGlowParticle extends AnimatedParticle {
    protected DivinityGlowParticle(ClientWorld world, double x, double y, double z, SpriteProvider spriteProvider) {
        super(world, x, y, z, spriteProvider,0);
        this.setMaxAge(15);
        this.setSpriteForAge(spriteProvider);
        this.red = 1.0F;
        this.green=1.0F;
        this.blue=1.0F;
        this.alpha=1.0F;
        this.scale=0.0F;
    }
    @Override
    public ParticleTextureSheet getType() {
        return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Override
    public void tick() {
        super.tick();
        this.setSpriteForAge(this.spriteProvider);
        float t=(float) this.age / this.maxAge;
        this.scale=5.0F * (1.0F - (1.0F - t) * (1.0F - t));
        this.setAlpha((1.0F - (t*t)));
    }
    @Override
    public int getBrightness(float partialTick) {
        return 0xF000F0;
    }

    public static class Factory implements ParticleFactory<SimpleParticleType> {
        private final SpriteProvider spriteProvider;

        public Factory(SpriteProvider spriteProvider) {
            this.spriteProvider = spriteProvider;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
            return new DivinityGlowParticle(world, x, y, z, spriteProvider);
        }
    }
}