package com.superduperdev2.bandw.enchantment;

import com.superduperdev2.bandw.Defiance;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registry;
import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import com.superduperdev2.bandw.enchantment.effect.SunderbeamEnchantmentEffect;

public class ModEnchantmentEffects {
    public static final RegistryKey<Enchantment> SUNDERBEAM=of("sunderbeam");
    public static MapCodec<SunderbeamEnchantmentEffect> SUNDERBEAM_EFFECT=register("sunderbeam_effect", SunderbeamEnchantmentEffect.CODEC);
    private static RegistryKey<Enchantment> of(String path) {
		Identifier id = Identifier.of(Defiance.MOD_ID,path);
		return RegistryKey.of(RegistryKeys.ENCHANTMENT,id);
	};
    private static <T extends EnchantmentEntityEffect> MapCodec<T> register(String id, MapCodec<T> codec) {
        return Registry.register(Registries.ENCHANTMENT_ENTITY_EFFECT_TYPE,Identifier.of(Defiance.MOD_ID, id),codec);
	};
    public static void registerEnchantmentEffects(){
        Defiance.LOGGER.info("Registering EnchantmentEffects for " + Defiance.MOD_ID);
    };
};