package com.superduperdev2.bandw.client.render.entity;

import com.superduperdev2.bandw.client.DefianceClient;
import com.superduperdev2.bandw.client.render.entity.model.ModEntityModelLayers;
import com.superduperdev2.bandw.client.render.entity.state.WalkerEntityRenderState;
import com.superduperdev2.bandw.client.render.entity.model.WalkerEntityModel;
import com.superduperdev2.bandw.entity.WalkerEntity;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;

public class WalkerEntityRenderer extends MobEntityRenderer<WalkerEntity,WalkerEntityRenderState,WalkerEntityModel> {
    private static final Identifier TEXTURE = Identifier.of(DefianceClient.MOD_ID, "textures/entity/walker.png");
    public WalkerEntityRenderer(EntityRendererFactory.Context context) {
        super(context,new WalkerEntityModel(context.getPart(ModEntityModelLayers.WALKER)),0.6f);
    };
    @Override
    public Identifier getTexture(WalkerEntityRenderState state){
        return TEXTURE;
    };
    @Override
    public WalkerEntityRenderState createRenderState() {
        return new WalkerEntityRenderState(); // You can flesh this out later
    };
};