package com.superduperdev2.bandw.client.render.entity.feature;

import com.superduperdev2.bandw.client.DefianceClient;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.feature.EndermanEyesFeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.EndermanEntityModel;
import net.minecraft.client.render.entity.state.EndermanEntityRenderState;
import net.minecraft.util.Identifier;
public class DarkEndermanEyesFeatureRenderer extends EndermanEyesFeatureRenderer {
     private static final Identifier DARK_EYES_TEXTURE = Identifier.of(DefianceClient.MOD_ID, "textures/entity/dark_enderman/dark_enderman_eyes.png");

    public DarkEndermanEyesFeatureRenderer(FeatureRendererContext<EndermanEntityRenderState, EndermanEntityModel<EndermanEntityRenderState>> context, EndermanEntityModel<EndermanEntityRenderState> model) {
        super(context);
    }
    public RenderLayer getEyesTexture() {
      return RenderLayer.getEyes(DARK_EYES_TEXTURE);
   }
}

