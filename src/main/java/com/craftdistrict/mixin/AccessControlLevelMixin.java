package com.craftdistrict.mixin;

import com.craftdistrict.access.AccessDoorSecurity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Level.class)
public abstract class AccessControlLevelMixin {
    @Inject(method = "destroyBlock", at = @At("HEAD"), cancellable = true)
    private void craftdistrict$protectIndirectDestruction(BlockPos pos, boolean drop, Entity source,
                                                          int depth, CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof ServerLevel server
                && AccessDoorSecurity.protectedBlock(server, pos, server.getBlockState(pos))) cir.setReturnValue(false);
    }
}
