package com.superduperdev2.bandw.entity.damage;

import com.superduperdev2.bandw.Defiance;
import net.minecraft.util.Identifier;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryKey;
import net.minecraft.entity.damage.DamageType;

public class ModDamageSources {
    public static final RegistryKey<DamageType> CASSHEN_EXPLOSION = registerDamageSource("casshen_explode");
    public static final RegistryKey<DamageType> CASSHEN_BEAM = registerDamageSource("casshen_beam");
    public static final RegistryKey<DamageType> PURE_DIVINITY_STRIKE = registerDamageSource("pure_divinity_strike");
    public static final RegistryKey<DamageType> SEVERING_STRIKE = registerDamageSource("severing_strike");
    public static final RegistryKey<DamageType> NONSEVERING_STRIKE = registerDamageSource("nonsevering_strike");
    public static final RegistryKey<DamageType> FRACTURED = registerDamageSource("fractured");
    public static final RegistryKey<DamageType> DARKENED = registerDamageSource("darkened");
    public static final RegistryKey<DamageType> CRYSTAL_INFESTATION = registerDamageSource("crystal_infestation");
    private static RegistryKey<DamageType> registerDamageSource(String name) {
        return RegistryKey.of(RegistryKeys.DAMAGE_TYPE, Identifier.of(Defiance.MOD_ID, name));
    }
    public static void registerDamageSources() {
        Defiance.LOGGER.info("Registering damage types for " + Defiance.MOD_ID);
    }
}