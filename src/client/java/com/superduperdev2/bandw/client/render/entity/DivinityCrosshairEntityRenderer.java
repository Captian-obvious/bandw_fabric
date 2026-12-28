package com.superduperdev2.bandw.client.render.entity;

import com.superduperdev2.bandw.client.DefianceClient;
import com.superduperdev2.bandw.client.render.entity.model.ModEntityModelLayers;
import com.superduperdev2.bandw.client.render.entity.state.DivinityCrosshairEntityRenderState;
import com.superduperdev2.bandw.client.render.entity.model.DivinityCrosshairEntityModel;
import com.superduperdev2.bandw.entity.custom.DivinityCrosshairEntity;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
// import net.minecraft.client.render.RenderLayer;
// import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public class DivinityCrosshairEntityRenderer extends MobEntityRenderer<DivinityCrosshairEntity, DivinityCrosshairEntityRenderState, DivinityCrosshairEntityModel> {
    private static final Identifier TEXTURE = Identifier.of(DefianceClient.MOD_ID, "textures/entity/pure_divinity/crosshair.png");
    // private static final Identifier BEAM_TEXTURE = Identifier.of(DefianceClient.MOD_ID, "textures/entity/pure_divinity/beam.png");
    public DivinityCrosshairEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new DivinityCrosshairEntityModel(context.getPart(ModEntityModelLayers.DIVINITY_CROSSHAIR)), 0.0F);
    }
    @Override
    public Identifier getTexture(DivinityCrosshairEntityRenderState state) {
        return TEXTURE;
    }
    @Override
    protected int getSkyLight(DivinityCrosshairEntity entity, BlockPos pos) {
        return 15;
    }
    @Override
    protected int getBlockLight(DivinityCrosshairEntity entity, BlockPos pos) {
        return 15;
    }
    @Override
    public DivinityCrosshairEntityRenderState createRenderState() {
        return new DivinityCrosshairEntityRenderState();
    }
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
    @Override
    public void render(DivinityCrosshairEntityRenderState state, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        super.render(state, matrices, vertexConsumers, light);
        if (state.hasAttacked && !state.isDespawning) {
        //     matrices.push();
        //     matrices.translate(0.0, 0.0, 0.0);
        //     matrices.scale(1.0F, 1.0F, 1.0F);
        //     VertexConsumer vertexConsumer = vertexConsumers.getBuffer(RenderLayer.getEyes(BEAM_TEXTURE));
        //     vertexConsumer.vertex(matrices.peek().getPositionMatrix(), 0.0F, 0.0F, 0.0F).color(1.0F, 1.0F, 1.0F, 1.0F).light(light).texture(0.0F, 0.0F);
        //     vertexConsumer.vertex(matrices.peek().getPositionMatrix(), 0.0F, 0.0F, 1.0F).color(1.0F, 1.0F, 1.0F, 1.0F).light(light).texture(0.0F, 1.0F);
        //     vertexConsumer.vertex(matrices.peek().getPositionMatrix(), 1.0F, 0.0F, 1.0F).color(1.0F, 1.0F, 1.0F, 1.0F).light(light).texture(1.0F, 1.0F);
        //     vertexConsumer.vertex(matrices.peek().getPositionMatrix(), 1.0F, 0.0F, 0.0F).color(1.0F, 1.0F, 1.0F, 1.0F).light(light).texture(1.0F, 0.0F);

        //     matrices.pop();
        }
    }
}
