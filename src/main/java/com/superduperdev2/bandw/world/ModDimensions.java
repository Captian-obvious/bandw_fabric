package com.superduperdev2.bandw.world;

// Imports
import com.superduperdev2.bandw.Defiance;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public class ModDimensions {
    public static final RegistryKey<World> THE_VOID=RegistryKey.of(RegistryKeys.WORLD,Identifier.of(Defiance.MOD_ID,"the_void"));
    public static void registerDimensions(){
        Defiance.LOGGER.info("Registering dimensions for " + Defiance.MOD_ID);
    };
};