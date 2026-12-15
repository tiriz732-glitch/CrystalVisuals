package com.visuals.hand.mixin;

import com.visuals.hand.HandVisualsClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {

    @Inject(
        method = "renderFirstPersonItem",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"
        )
    )
    private void onRenderItem(
            AbstractClientPlayerEntity player,
            float tickDelta,
            float pitch,
            Hand hand,
            float swingProgress,
            ItemStack item,
            float equipProgress,
            MatrixStack matrices,
            VertexConsumerProvider vertexConsumers,
            int light,
            CallbackInfo ci
    ) {
        boolean isMainHand = (hand == Hand.MAIN_HAND);
        int side = (player.getMainArm() == Arm.RIGHT ? 1 : -1) * (isMainHand ? 1 : -1);

        matrices.translate(
            HandVisualsClient.mainHandX * side,
            HandVisualsClient.mainHandY,
            HandVisualsClient.mainHandZ
        );

        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(HandVisualsClient.rotateX));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(HandVisualsClient.rotateY * side));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(HandVisualsClient.rotateZ * side));

        if (swingProgress > 0.0f) {
            float smoothSwing = (float) Math.sin(swingProgress * Math.PI);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-25.0f * smoothSwing * HandVisualsClient.swingAngleMultiplier));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-15.0f * smoothSwing * side));
        }

        float scale = HandVisualsClient.itemScale;
        matrices.scale(scale, scale, scale);
    }
}
