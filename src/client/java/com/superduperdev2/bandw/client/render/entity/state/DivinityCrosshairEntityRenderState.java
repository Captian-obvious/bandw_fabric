package com.superduperdev2.bandw.client.render.entity.state;

import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.AnimationState;

public class DivinityCrosshairEntityRenderState extends LivingEntityRenderState {
    public AnimationState spawnAnimationState;
    public AnimationState despawnAnimationState;
    public AnimationState attackAnimationState;
    public boolean isSpawning;
    public boolean hasAttacked;
    public boolean isDespawning;
    public DivinityCrosshairEntityRenderState() {
        super();
    };
};
