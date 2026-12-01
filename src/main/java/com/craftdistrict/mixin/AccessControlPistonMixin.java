package com.craftdistrict.mixin;

import com.craftdistrict.access.AccessDoorSecurity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.piston.PistonStructureResolver;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(PistonStructureResolver.class)
public abstract class AccessControlPistonMixin {
    @Shadow @Final private Level level;
    @Shadow public abstract List<BlockPos> getToDestroy();
    @Shadow public abstract List<BlockPos> getToPush();

    @Inject(method = "resolve", at = @At("RETURN"), cancellable = true)
    private void craftdistrict$protectPistonTargets(CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() || !(level instanceof ServerLevel server)) return;
        for (BlockPos pos : getToDestroy()) {
            if (AccessDoorSecurity.protectedBlock(server, pos, server.getBlockState(pos))) { cir.setReturnValue(false); return; }
        }
        for (BlockPos pos : getToPush()) {
            if (AccessDoorSecurity.protectedBlock(server, pos, server.getBlockState(pos))) { cir.setReturnValue(false); return; }
        }
    }
}
