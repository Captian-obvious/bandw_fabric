package com.superduperdev2.bandw.client.render.block.entity;

import com.superduperdev2.bandw.block.entity.ModBlockEntities;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;

public class ModBlockEntityRenderers {
    public static void registerBlockEntityRenderers(){
        BlockEntityRendererFactories.register(ModBlockEntities.SHIELD_BLOCK_ENTITY,ShieldBlockEntityRenderer::new);
    };
};