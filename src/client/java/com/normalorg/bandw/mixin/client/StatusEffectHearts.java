package com.normalorg.bandw.mixin.client;

import com.normalorg.bandw.client.DefianceClient;
import com.normalorg.bandw.entity.effect.ModEffects;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class StatusEffectHearts {
    @Unique
    private static final Identifier DARKENING_HEARTS=Identifier.of(DefianceClient.MOD_ID,"textures/gui/hearts/darkening_hearts.png");
    @Unique
    private static final Identifier HALFSHADE_POISONING_HEARTS=Identifier.of(DefianceClient.MOD_ID,"textures/gui/hearts/halfshade_poisoning_hearts.png");
    @Unique
    private static final Identifier CRYSTAL_INFESTATION_HEARTS=Identifier.of(DefianceClient.MOD_ID,"textures/gui/hearts/crystal_infestation_hearts.png");
    @Inject(method = "drawHeart", at = @At("HEAD"), cancellable = true)
    private void drawEffectHeart(DrawContext ctx,InGameHud.HeartType type,int x,int y,boolean hardcore,boolean blinking,boolean half,CallbackInfo info){
        if (!blinking && MinecraftClient.getInstance().cameraEntity instanceof PlayerEntity player && (player.hasStatusEffect(ModEffects.DARKENING) || player.hasStatusEffect(ModEffects.HALFSHADE_POISONING) || player.hasStatusEffect(ModEffects.CRYSTAL_INFESTATION))){
            Identifier heartTexture = null;
            boolean hasCrystalInfestation = (player.hasStatusEffect(ModEffects.CRYSTAL_INFESTATION));
            // Determine which texture to use based on the effect
            if (type == InGameHud.HeartType.NORMAL) {
                if (player.hasStatusEffect(ModEffects.DARKENING)) {
                    heartTexture = DARKENING_HEARTS;
                } else if (player.hasStatusEffect(ModEffects.HALFSHADE_POISONING)) {
                    heartTexture = HALFSHADE_POISONING_HEARTS;
                }else if (hasCrystalInfestation) {
                    heartTexture = CRYSTAL_INFESTATION_HEARTS;
                }
                if (heartTexture == null) {
                    return;
                };
                ctx.drawTexture(RenderLayer::getGuiTextured,heartTexture,x,y,half ? 9.0F : 0.0F,0.0F,9,9,hasCrystalInfestation ? 27 : 18,9);
                info.cancel();
            } else if (type == InGameHud.HeartType.CONTAINER) {
                if (hasCrystalInfestation) {
                    heartTexture = CRYSTAL_INFESTATION_HEARTS;
                }
                if (heartTexture == null) {
                    return;
                };
                ctx.drawTexture(RenderLayer::getGuiTextured,heartTexture,x,y,18.0F,0.0F,9,9,27,9);
                info.cancel();
            };
        };
    };
};
