package com.superduperdev2.bandw.client.render.entity.model;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.model.EntityModel;
import com.superduperdev2.bandw.client.render.entity.state.DivinityCrosshairEntityRenderState;
import com.superduperdev2.bandw.client.render.entity.animation.DivinityCrosshairEntityAnimations;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.model.Dilation;
public class DivinityCrosshairEntityModel extends EntityModel<DivinityCrosshairEntityRenderState> {
    public DivinityCrosshairEntityModel(ModelPart root) {
        super(root,RenderLayer::getEyes);
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData bone = modelPartData.addChild("bone", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 24.0F, 0.0F));
        bone.addChild("cube_r1", ModelPartBuilder.create().uv(-32, 0).cuboid(-16.0F, 0.0F, -16.0F, 32.0F, 0.05F, 32.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
        return TexturedModelData.of(modelData, 32, 32);
    }
    @Override
    public void setAngles(DivinityCrosshairEntityRenderState state) {
        super.setAngles(state);
		if (state.spawnAnimationState != null && state.isSpawning) {
            this.animate(state.spawnAnimationState,DivinityCrosshairEntityAnimations.SPAWN, state.age);
        }
        if (state.despawnAnimationState != null && state.isDespawning) {
            this.animate(state.despawnAnimationState,DivinityCrosshairEntityAnimations.DESPAWN, state.age);
        }
        if (state.attackAnimationState != null && state.hasAttacked) {
            this.animate(state.attackAnimationState,DivinityCrosshairEntityAnimations.ATTACK, state.age);
        }
    }
}