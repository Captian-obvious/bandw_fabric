package com.superduperdev2.bandw.client.render.entity;

import com.superduperdev2.bandw.client.DefianceClient;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.ZombieEntityRenderer;
import net.minecraft.client.render.entity.state.ZombieEntityRenderState;
import net.minecraft.util.Identifier;

public class DarkZombieEntityRenderer extends ZombieEntityRenderer {
    private static final Identifier DARK_TEXTURE = Identifier.of(DefianceClient.MOD_ID, "textures/entity/dark_zombie.png");
    public DarkZombieEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
    };
    @Override
    public Identifier getTexture(ZombieEntityRenderState state) {
        return DARK_TEXTURE;
    }
}