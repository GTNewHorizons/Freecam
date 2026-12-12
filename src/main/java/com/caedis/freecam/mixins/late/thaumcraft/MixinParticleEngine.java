package com.caedis.freecam.mixins.late.thaumcraft;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.entity.RenderManager;

import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.caedis.freecam.camera.FreecamController;

import thaumcraft.client.fx.ParticleEngine;

@Mixin(value = ParticleEngine.class, remap = false)
public class MixinParticleEngine {

    @Redirect(
        method = "onRenderWorldLast",
        at = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/particle/EntityFX;interpPosZ:D",
            opcode = Opcodes.PUTSTATIC,
            remap = true))
    private static void freecam$useCameraOrigin(double z) {
        if (FreecamController.instance()
            .isActive()) {
            EntityFX.interpPosX = RenderManager.renderPosX;
            EntityFX.interpPosY = RenderManager.renderPosY;
            z = RenderManager.renderPosZ;
        }
        EntityFX.interpPosZ = z;
    }
}
