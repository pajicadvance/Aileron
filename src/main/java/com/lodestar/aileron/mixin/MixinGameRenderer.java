package com.lodestar.aileron.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.lodestar.aileron.CompatFlags;
import com.lodestar.aileron.Aileron;
import com.lodestar.aileron.accessor.AileronCamera;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? >=26.3 {
import net.minecraft.client.renderer.state.level.CameraRenderState;
//?} else {
/*import net.minecraft.client.DeltaTracker;
*///?}

@Mixin(GameRenderer.class)
public class MixinGameRenderer {

	@Shadow @Final private Camera mainCamera;
	@Unique private float smoothDeltaMovementSpeed = 0.0f;

	@Inject(
            method = "renderLevel",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/GameRenderer;bobHurt(Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;)V"
            )
    )
	public void renderLevel(
			/*? <26.3 {*//*DeltaTracker deltaTracker,*//*?}*/
			CallbackInfo ci,
			/*? >=26.3 {*/@Local(name = "cameraState") CameraRenderState cameraState,/*?}*/
			@Local(name = "bobStack") PoseStack bobStack
	) {
		Minecraft minecraft = Minecraft.getInstance();
		LocalPlayer player = minecraft.player;
		if (player != null && player.isFallFlying() && !(CompatFlags.CAMERA_OVERHAUL_LOADED || CompatFlags.BARREL_ROLL_LOADED)) {
			//~ if >26.2 'mainCamera.getCameraEntityPartialTicks(deltaTracker)' -> 'cameraState.cameraEntityPartialTicks'
			float partial = cameraState.cameraEntityPartialTicks;

			float roll = ((AileronCamera) mainCamera).aileron$getSmoothedEMADifference(player, partial) * 0.225f;
			float deltaMovementSpeed = (float) player.getDeltaMovement().length();
			smoothDeltaMovementSpeed = Mth.lerp(0.2f, smoothDeltaMovementSpeed, deltaMovementSpeed);
			float rotation = (float) (roll * smoothDeltaMovementSpeed * Aileron.CONFIG.cameraSettings.cameraRollScale.get());

			if (Aileron.CONFIG.cameraSettings.doCameraRoll.get())
				//~ if >26.2 'mulPose(Axis.ZP.rotationDegrees(rotation))' -> 'rotateDegrees(Axis.ZP, rotation)'
				bobStack.rotateDegrees(Axis.ZP, rotation);
		}
	}
}
