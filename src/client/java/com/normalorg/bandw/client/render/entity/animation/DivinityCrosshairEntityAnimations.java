package com.normalorg.bandw.client.render.entity.animation;

import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.animation.AnimationHelper;
import net.minecraft.client.render.entity.animation.Keyframe;
import net.minecraft.client.render.entity.animation.Transformation;
public class DivinityCrosshairEntityAnimations {
    public static final Animation SPAWN = Animation.Builder.create(0.25F)
        .addBoneAnimation("bone", new Transformation(Transformation.Targets.SCALE, 
            new Keyframe(0.0F, AnimationHelper.createScalingVector(0.0F, 1.0F, 0.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.25F, AnimationHelper.createScalingVector(1.0F, 1.0F, 1.0F), Transformation.Interpolations.LINEAR)
        ))
        .build();

    public static final Animation ATTACK = Animation.Builder.create(0.25F)
        .addBoneAnimation("bone", new Transformation(Transformation.Targets.SCALE, 
            new Keyframe(0.0F, AnimationHelper.createScalingVector(1.0F, 1.0F, 1.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(0.25F, AnimationHelper.createScalingVector(1.5F, 1.0F, 1.5F), Transformation.Interpolations.LINEAR)
        ))
        .build();

    public static final Animation DESPAWN = Animation.Builder.create(2.0F)
        .addBoneAnimation("bone", new Transformation(Transformation.Targets.SCALE, 
            new Keyframe(0.0F, AnimationHelper.createScalingVector(1.0F, 1.0F, 1.0F), Transformation.Interpolations.LINEAR),
            new Keyframe(2.0F, AnimationHelper.createScalingVector(0.0F, 1.0F, 0.0F), Transformation.Interpolations.LINEAR)
        ))
        .build();
}
