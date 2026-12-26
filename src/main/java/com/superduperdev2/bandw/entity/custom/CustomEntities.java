package com.superduperdev2.bandw.entity.custom;

import com.superduperdev2.bandw.Defiance;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryKey;

public class CustomEntities {
    public static final EntityType<DivinityCrosshairEntity> DIVINITY_CROSSHAIR=registerEntity("divinity_crosshair", DivinityCrosshairEntity::new, SpawnGroup.AMBIENT, 0.05f, 0.05f);
    public static final EntityType<CasseChainesEffectEntity> CASSE_CHAINES_EFFECT=registerEntity("casse_chaines_effect", CasseChainesEffectEntity::new, SpawnGroup.AMBIENT, 0.05f, 0.05f);
    private static <T extends Entity> EntityType<T> registerEntity(String name, EntityType.EntityFactory<T> factory, SpawnGroup group, float width, float height) {
        RegistryKey<EntityType<?>> key = RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(Defiance.MOD_ID, name));
        return Registry.register(Registries.ENTITY_TYPE, key, EntityType.Builder.create(factory, group).dimensions(width, height).build(key));
    };
    public static void registerCustomEntities() {
        Defiance.LOGGER.info("Registering Custom Entities for " + Defiance.MOD_ID);
    }
}
