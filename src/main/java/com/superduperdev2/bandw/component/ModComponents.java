package com.superduperdev2.bandw.component;

import com.superduperdev2.bandw.Defiance;
import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentType;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;

public class ModComponents {
    public static final ComponentType<Integer> CHARGE_COMPONENT=Registry.register(Registries.DATA_COMPONENT_TYPE,Identifier.of(Defiance.MOD_ID,"charge"),ComponentType.<Integer>builder().codec(Codec.INT).build());
    public static void registerComponents() {
        Defiance.LOGGER.info("Registering {} components for "+Defiance.MOD_ID);
    };
};