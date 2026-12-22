package com.superduperdev2.bandw.entity;

import com.superduperdev2.bandw.Defiance;
import com.superduperdev2.bandw.entity.custom.CustomEntityAttributes;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

public class ModEntityAttributes {
    public static void registerAttributes() {
        Defiance.LOGGER.info("Registering Entity Attributes for " + Defiance.MOD_ID);
        FabricDefaultAttributeRegistry.register(ModEntities.DARK_ENDERMAN,DarkEndermanEntity.createEndermanAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.DARK_ZOMBIE,DarkZombieEntity.createZombieAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.WALKER,WalkerEntity.createWalkerAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.LASER_TURRET,LaserTurretEntity.createLaserTurretAttributes());
        CustomEntityAttributes.registerCustomAttributes();
    };
};
