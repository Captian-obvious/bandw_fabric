package com.superduperdev2.bandw.client.render.entity.model;

import com.superduperdev2.bandw.client.DefianceClient;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class ModEntityModelLayers {
    public static final EntityModelLayer WALKER = new EntityModelLayer(Identifier.of(DefianceClient.MOD_ID, "walker"),"main");
    public static final EntityModelLayer LASER_TURRET = new EntityModelLayer(Identifier.of(DefianceClient.MOD_ID, "laser_turret"),"main");
    public static final EntityModelLayer DIVINITY_CROSSHAIR = new EntityModelLayer(Identifier.of(DefianceClient.MOD_ID, "divinity_crosshair"),"main");    
    public static final EntityModelLayer CASSE_CHAINES_EFFECT = new EntityModelLayer(Identifier.of(DefianceClient.MOD_ID, "casse_chaines_effect"),"main");
    public static void registerEntityModelLayers() {
        DefianceClient.LOGGER.info("Registering entity model layers for "+ DefianceClient.MOD_ID);
        EntityModelLayerRegistry.registerModelLayer(WALKER, WalkerEntityModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(LASER_TURRET, LaserTurretEntityModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(DIVINITY_CROSSHAIR, DivinityCrosshairEntityModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(CASSE_CHAINES_EFFECT, CasseChainesEffectEntityModel::getTexturedModelData);
    };
};