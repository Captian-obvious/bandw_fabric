package com.superduperdev2.bandw.client.render.entity;

import com.superduperdev2.bandw.client.render.entity.state.CasseChainesEffectEntityRenderState;
import com.superduperdev2.bandw.entity.custom.CasseChainesEffectEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.EntityRenderer;

public class CasseChainesEffectEntityRenderer extends EntityRenderer<CasseChainesEffectEntity, CasseChainesEffectEntityRenderState> {
    public CasseChainesEffectEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
    }
    @Override
    protected float getShadowRadius(CasseChainesEffectEntityRenderState state) {
        return 0.0F;
    };
    @Override
    public CasseChainesEffectEntityRenderState createRenderState() {
        return new CasseChainesEffectEntityRenderState();
    }
}
