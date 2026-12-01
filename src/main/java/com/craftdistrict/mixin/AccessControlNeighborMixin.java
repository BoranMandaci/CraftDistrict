package com.craftdistrict.mixin;

import com.craftdistrict.access.AccessDoorSecurity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Block.class)
public abstract class AccessControlNeighborMixin {
    @Inject(method = "updateOrDestroy(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;II)V",
            at = @At("HEAD"), cancellable = true)
    private static void craftdistrict$protectNeighborRemoval(BlockState state, BlockState replacement,
            LevelAccessor level, BlockPos pos, int flags, int recursion, CallbackInfo ci) {
        if (state.getBlock() != replacement.getBlock() && level instanceof ServerLevel server
                && server.getBlockState(pos) == state && AccessDoorSecurity.protectedBlock(server, pos, state)) ci.cancel();
    }
}
