package com.superduperdev2.bandw.entity.custom;

import com.superduperdev2.bandw.Defiance;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

public class CustomEntityAttributes {
    public static void registerCustomAttributes() {
        Defiance.LOGGER.info("Registering Custom Entity Attributes for " + Defiance.MOD_ID);
        FabricDefaultAttributeRegistry.register(CustomEntities.DIVINITY_CROSSHAIR,DivinityCrosshairEntity.createDivinityCrosshairAttributes());
        FabricDefaultAttributeRegistry.register(CustomEntities.CASSE_CHAINES_EFFECT,CasseChainesEffectEntity.createCasseChainesEffectAttributes());
    };
};