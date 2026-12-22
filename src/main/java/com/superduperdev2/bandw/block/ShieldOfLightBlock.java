package com.superduperdev2.bandw.block;

import com.mojang.serialization.MapCodec;
import com.superduperdev2.bandw.block.entity.ShieldBlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;

public class ShieldOfLightBlock extends BlockWithEntity {
    public ShieldOfLightBlock(Settings settings) {
        super(settings);
    };
    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return createCodec(ShieldOfLightBlock::new);
    };
    @Override
    public BlockEntity createBlockEntity(BlockPos pos,BlockState state) {
        ShieldBlockEntity h=new ShieldBlockEntity(pos,state);
        h.initialize();
        return h;
    };
    public boolean hasBlockEntity() {
        return true;
    };
};