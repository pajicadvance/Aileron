package com.lodestar.aileron.mixin;

import com.lodestar.aileron.AileronGuiRender;
//? <=26.3 {
/*import net.minecraft.client.DeltaTracker;
*///?}
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public class GuiMixin {

	@ModifyArg(
            method = "extractItemHotbar",
            at = @At(
                    value = "INVOKE",
                    //? >26.3 {
                    target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V",
                    //?} else {
                    /*//~ if >26.2 'blaze3d' -> 'renderpearl/api'
                    target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V",
                    *///?}
                    ordinal = 4
            ),
            index = 2
    )
	public int moveAttackIndicatorBackground(int x) {
        return AileronGuiRender.moveAttackIndicator(x);
    }

    @ModifyArg(
            method = "extractItemHotbar",
            at = @At(
                    value = "INVOKE",
                    //? >26.3 {
                    target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIIIIIII)V"
                    //?} else {
                    /*//~ if >26.2 'blaze3d' -> 'renderpearl/api'
                    target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIIIIIII)V"
                    *///?}
            ),
            index = 6
    )
    public int moveAttackIndicatorProgress(int x) {
        return AileronGuiRender.moveAttackIndicator(x);
    }

	@Inject(
            method = "extractItemHotbar",
            at = @At(value = "TAIL")
    )
	//? >26.3 {
	public void renderSmokeStackBar(GuiGraphicsExtractor graphics, CallbackInfo ci) {
	//?} else {
	/*public void renderSmokeStackBar(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
	*///?}
		AileronGuiRender.renderSmokeStackBar(graphics);
	}
}
