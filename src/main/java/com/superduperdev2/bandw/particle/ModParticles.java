package com.superduperdev2.bandw.particle;

import com.superduperdev2.bandw.Defiance;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModParticles {
    public static final SimpleParticleType DIVINITY_SPARKLE = registerFabricSimple("divinity_sparkle", true);
    public static final SimpleParticleType SEVERING = registerParticle("severing", FabricParticleTypes.simple());
    public static SimpleParticleType registerFabricSimple(String name,boolean alwaysShow) {
        return Registry.register(Registries.PARTICLE_TYPE, Identifier.of(Defiance.MOD_ID, name), FabricParticleTypes.simple());
    };
    public static SimpleParticleType registerParticle(String name,SimpleParticleType type) {
        return Registry.register(Registries.PARTICLE_TYPE, Identifier.of(Defiance.MOD_ID, name), type);
    };
    public static void registerParticles() {
        Defiance.LOGGER.info("Registering particles for " + Defiance.MOD_ID);
    };
};