package com.superduperdev2.bandw.client.particle;

import com.superduperdev2.bandw.client.DefianceClient;
import com.superduperdev2.bandw.particle.ModParticles;

import net.minecraft.client.particle.EndRodParticle;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;

public class ModParticlesClient {
    public static void registerParticleFactories() {
        DefianceClient.LOGGER.info("Registering particle factories for "+DefianceClient.MOD_ID);
        ParticleFactoryRegistry.getInstance().register(ModParticles.DIVINITY_SPARKLE, EndRodParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.SEVERING, SeveringParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.DIVINITY_GLOW, DivinityGlowParticle.Factory::new);
    }
}

//ITS PARTICLE TIME!!