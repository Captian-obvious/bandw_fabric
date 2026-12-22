package com.superduperdev2.bandw.potion;

import com.superduperdev2.bandw.Defiance;
// import com.superduperdev2.bandw.entity.effect.ModEffects;
// import net.minecraft.potion.Potion;
// import net.minecraft.entity.effect.StatusEffectInstance;
// import net.minecraft.registry.Registry;
// import net.minecraft.registry.Registries;
// import net.minecraft.util.Identifier;

public class ModPotions {
    //public static final Potion DARKENING_POTION=registerPotion("darkening_potion",new StatusEffectInstance(ModEffects.DARKENING, 200, 0));
    /*private static Potion registerPotion(String name, StatusEffectInstance effect) {
        Identifier id=Identifier.of(Defiance.MOD_ID,name);
        return Registry.register(Registries.POTION,id,new Potion(name,effect));
    };*/
    public static void registerPotions() {
        Defiance.LOGGER.info("Registering potions for " + Defiance.MOD_ID);
    };
};