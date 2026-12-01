package com.craftdistrict.mixin;

import com.craftdistrict.access.AccessControlData;
import com.craftdistrict.access.AccessDoorTarget;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayerGameMode.class)
public abstract class AccessControlCreativeBreakMixin {
    @Shadow protected ServerLevel level;
    @Shadow @Final protected ServerPlayer player;
    @Unique private AccessDoorTarget craftdistrict$linkedFrame;
    @Unique private Block craftdistrict$clickedBlock;

    @Inject(method = "destroyBlock", at = @At("HEAD"))
    private void craftdistrict$rememberLinkedFrame(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        craftdistrict$linkedFrame = null;
        if (!player.isCreative()) return;
        var state = level.getBlockState(pos);
        if (!AccessDoorTarget.supports(state.getBlock())) return;
        craftdistrict$clickedBlock = state.getBlock();
        craftdistrict$linkedFrame = AccessControlData.get(level).linkedTarget(pos, state);
    }

    @Inject(method = "destroyBlock", at = @At("RETURN"))
    private void craftdistrict$finishLinkedFrameRemoval(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        AccessDoorTarget target = craftdistrict$linkedFrame;
        craftdistrict$linkedFrame = null;
        if (target != null && cir.getReturnValueZ() && !level.getBlockState(pos).is(craftdistrict$clickedBlock))
            AccessControlData.get(level).finishCreativeRemoval(target);
    }
}
