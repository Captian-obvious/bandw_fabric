package com.normalorg.bandw.client.render.entity.state;

import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.AnimationState;

public class DivinityCrosshairEntityRenderState extends LivingEntityRenderState {
    public AnimationState animationState;
    public boolean isSpawning;
    public boolean hasAttacked;
    public boolean isDespawning;
    public DivinityCrosshairEntityRenderState() {
        super();
    };
};
