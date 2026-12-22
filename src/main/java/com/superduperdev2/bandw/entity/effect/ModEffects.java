package com.superduperdev2.bandw.entity.effect;

import com.superduperdev2.bandw.Defiance;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;

public class ModEffects {
    public static final RegistryEntry<StatusEffect> CORRUPTION=registerEffect("corruption", new CorruptionStatusEffect(StatusEffectCategory.HARMFUL, 0x015032));
    public static final RegistryEntry<StatusEffect> DARKENING=registerEffect("darkening", new DarkeningStatusEffect(StatusEffectCategory.HARMFUL, 0x111111));
    public static final RegistryEntry<StatusEffect> CLEANSING=registerEffect("cleansing", new CleansingStatusEffect(StatusEffectCategory.BENEFICIAL, 0x111111));
    public static final RegistryEntry<StatusEffect> HALFSHADE_POISONING=registerEffect("halfshade_poisoning", new HalfshadePoisoningStatusEffect(StatusEffectCategory.HARMFUL,0x9f9999));
    public static final RegistryEntry<StatusEffect> CRYSTAL_INFESTATION=registerEffect("crystal_infestation", new CrystalInfestationStatusEffect(StatusEffectCategory.HARMFUL,0x10d6f0));
    public static final RegistryEntry<StatusEffect> FRACTURED_WEAKNESS=registerEffect("fractured_weakness", new FracturedWeaknessStatusEffect(StatusEffectCategory.HARMFUL,0xaec6cf));
    private static RegistryEntry<StatusEffect> registerEffect(String name, StatusEffect effect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(Defiance.MOD_ID, name), effect);
    }
    public static void registerEffects() {
        Defiance.LOGGER.info("Registering effects for " + Defiance.MOD_ID);
    };
};