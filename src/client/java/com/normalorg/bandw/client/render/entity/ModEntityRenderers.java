package com.normalorg.bandw.client.render.entity;

import com.normalorg.bandw.client.DefianceClient;
import com.normalorg.bandw.entity.ModEntities;
import com.normalorg.bandw.entity.custom.CustomEntities;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.EntityRendererFactory;

public class ModEntityRenderers {
    public static void registerEntityRenderers() {
        DefianceClient.LOGGER.info("Registering entity renderers for "+ DefianceClient.MOD_ID);
        EntityRendererRegistry.register(ModEntities.DARK_ENDERMAN, (EntityRendererFactory.Context context) -> new DarkEndermanEntityRenderer(context));
        EntityRendererRegistry.register(ModEntities.DARK_ZOMBIE, (EntityRendererFactory.Context context) -> new DarkZombieEntityRenderer(context));
        EntityRendererRegistry.register(ModEntities.WALKER, (EntityRendererFactory.Context context) -> new WalkerEntityRenderer(context));
        EntityRendererRegistry.register(ModEntities.LASER_TURRET, (EntityRendererFactory.Context context) -> new LaserTurretEntityRenderer(context));
        EntityRendererRegistry.register(CustomEntities.DIVINITY_CROSSHAIR, (EntityRendererFactory.Context context) -> new DivinityCrosshairEntityRenderer(context));
    };
};
