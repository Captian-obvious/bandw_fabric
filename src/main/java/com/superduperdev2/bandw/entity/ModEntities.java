package com.superduperdev2.bandw.entity;
import net.minecraft.entity.Entity;
import com.superduperdev2.bandw.Defiance;
import com.superduperdev2.bandw.entity.custom.CustomEntities;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryKey;

public class ModEntities {
    public static final EntityType<DarkEndermanEntity> DARK_ENDERMAN=registerEntity("dark_enderman", DarkEndermanEntity::new, SpawnGroup.MONSTER, 0.6f, 2.9f);
    public static final EntityType<DarkZombieEntity> DARK_ZOMBIE=registerEntity("dark_zombie", DarkZombieEntity::new, SpawnGroup.MONSTER, 0.6f, 2.9f);
    public static final EntityType<WalkerEntity> WALKER=registerEntity("walker", WalkerEntity::new, SpawnGroup.MONSTER, 0.6f, 2.9f);
    public static final EntityType<LaserTurretEntity> LASER_TURRET=registerEntity("laser_turret", LaserTurretEntity::new, SpawnGroup.CREATURE, 0.6f, 2.9f);
    private static <T extends Entity> EntityType<T> registerEntity(String name, EntityType.EntityFactory<T> factory, SpawnGroup group, float width, float height) {
        RegistryKey<EntityType<?>> key = RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(Defiance.MOD_ID, name));
        return Registry.register(Registries.ENTITY_TYPE, key, EntityType.Builder.create(factory, group).dimensions(width, height).build(key));
    };
    public static void registerEntities() {
        Defiance.LOGGER.info("Registering Entities for " + Defiance.MOD_ID);
        CustomEntities.registerCustomEntities();
    };
};
