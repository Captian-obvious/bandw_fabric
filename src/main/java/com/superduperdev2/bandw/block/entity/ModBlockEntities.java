package com.superduperdev2.bandw.block.entity;

import com.superduperdev2.bandw.Defiance;
import com.superduperdev2.bandw.block.ModBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.Block;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.BlockEntity;

public class ModBlockEntities {
    public static final BlockEntityType<ShieldBlockEntity> SHIELD_BLOCK_ENTITY=register("shield",ShieldBlockEntity::new,ModBlocks.SHIELD_OF_LIGHT_BLOCK);
    private static <T extends BlockEntity> BlockEntityType<T> register(String name,FabricBlockEntityTypeBuilder.Factory<? extends T> entityFactory,Block... blocks) {
        Identifier id=Identifier.of(Defiance.MOD_ID,name);
        return Registry.register(Registries.BLOCK_ENTITY_TYPE,id,FabricBlockEntityTypeBuilder.<T>create(entityFactory,blocks).build());
    };
    public static void registerBlockEntities() {
        Defiance.LOGGER.info("Registering block entities for " + Defiance.MOD_ID);
    };
};