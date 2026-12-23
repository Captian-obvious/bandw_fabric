package com.superduperdev2.bandw.entity.damage;

import com.superduperdev2.bandw.Defiance;
import net.minecraft.util.Identifier;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryKey;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.damage.DamageSources;
import net.minecraft.entity.damage.DamageSource;

public class ModDamageSources {
    public static final RegistryKey<DamageType> CASSHEN_EXPLOSION = registerDamageSource("casshen_explode");
    public static final RegistryKey<DamageType> CASSHEN_BEAM = registerDamageSource("casshen_beam");
    public static final RegistryKey<DamageType> PURE_DIVINITY_STRIKE = registerDamageSource("pure_divinity_strike");
    public static final RegistryKey<DamageType> SEVERING_STRIKE = registerDamageSource("severing_strike");
    public static final RegistryKey<DamageType> NONSEVERING_STRIKE = registerDamageSource("nonsevering_strike");
    public static final RegistryKey<DamageType> FRACTURED = registerDamageSource("fractured");
    public static final RegistryKey<DamageType> DARKENED = registerDamageSource("darkened");
    public static final RegistryKey<DamageType> CRYSTAL_INFESTATION = registerDamageSource("crystal_infestation");
    private final DamageSource darkened;
    private final DamageSource fractured;
    private final DamageSource nonseveringStrike;
    private final DamageSource severingStrike;
    private final DamageSource pureDivinityStrike;
    private final DamageSource casshenBeam;
    private final DamageSource casshenExplosion;
    private final DamageSource crystalInfestation;
    private static RegistryKey<DamageType> registerDamageSource(String name) {
        return RegistryKey.of(RegistryKeys.DAMAGE_TYPE, Identifier.of(Defiance.MOD_ID, name));
    }
    public ModDamageSources(DamageSources damageSources) {
        this.darkened=damageSources.create(DARKENED);
        this.fractured=damageSources.create(FRACTURED);
        this.nonseveringStrike=damageSources.create(NONSEVERING_STRIKE);
        this.severingStrike=damageSources.create(SEVERING_STRIKE);
        this.pureDivinityStrike=damageSources.create(PURE_DIVINITY_STRIKE);
        this.casshenBeam=damageSources.create(CASSHEN_BEAM);
        this.casshenExplosion=damageSources.create(CASSHEN_EXPLOSION);
        this.crystalInfestation=damageSources.create(CRYSTAL_INFESTATION);
    }
    public DamageSource darkened() {
        return this.darkened;
    }
    public DamageSource fractured() {
        return this.fractured;
    }
    public DamageSource nonseveringStrike() {
        return this.nonseveringStrike;
    }
    public DamageSource severingStrike() {
        return this.severingStrike;
    }
    public DamageSource pureDivinityStrike() {
        return this.pureDivinityStrike;
    }
    public DamageSource casshenBeam() {
        return this.casshenBeam;
    }
    public DamageSource casshenExplosion() {
        return this.casshenExplosion;
    }
    public DamageSource crystalInfestation() {
        return this.crystalInfestation;
    }
    public static void registerDamageSources() {
        Defiance.LOGGER.info("Registering damage types for " + Defiance.MOD_ID);
    }
}