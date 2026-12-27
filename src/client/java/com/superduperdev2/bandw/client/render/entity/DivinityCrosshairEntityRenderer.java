package com.superduperdev2.bandw.client.render.entity;

import com.superduperdev2.bandw.client.DefianceClient;
import com.superduperdev2.bandw.client.render.entity.model.ModEntityModelLayers;
import com.superduperdev2.bandw.client.render.entity.state.DivinityCrosshairEntityRenderState;
import com.superduperdev2.bandw.client.render.entity.model.DivinityCrosshairEntityModel;
import com.superduperdev2.bandw.entity.custom.DivinityCrosshairEntity;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;

public class DivinityCrosshairEntityRenderer extends MobEntityRenderer<DivinityCrosshairEntity, DivinityCrosshairEntityRenderState, DivinityCrosshairEntityModel> {
    private static final Identifier TEXTURE = Identifier.of(DefianceClient.MOD_ID, "textures/entity/pure_divinity_crosshair.png");

    public DivinityCrosshairEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new DivinityCrosshairEntityModel(context.getPart(ModEntityModelLayers.DIVINITY_CROSSHAIR)), 0.5F);
    }

    @Override
    public Identifier getTexture(DivinityCrosshairEntityRenderState state) {
        return TEXTURE;
    }
    @Override
    public DivinityCrosshairEntityRenderState createRenderState() {
        return new DivinityCrosshairEntityRenderState();
    };
    @Override
    protected float getShadowRadius(DivinityCrosshairEntityRenderState state) {
      return 0.0F;
    };
    @Override
    public void updateRenderState(DivinityCrosshairEntity entity, DivinityCrosshairEntityRenderState state, float tickDelta) {
        super.updateRenderState(entity, state, tickDelta);
        state.spawnAnimationState = entity.spawnAnimationState;
        state.despawnAnimationState = entity.despawnAnimationState;
        state.attackAnimationState = entity.attackAnimationState;
        state.isSpawning = entity.isSpawning;
        state.hasAttacked = entity.hasAttacked;
        state.isDespawning = entity.isDespawning;
    }
}
