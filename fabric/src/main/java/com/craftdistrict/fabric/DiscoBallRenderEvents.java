package com.craftdistrict.fabric;

import com.craftdistrict.client.DiscoBallProjections;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;

public final class DiscoBallRenderEvents implements ClientModInitializer {
    @Override public void onInitializeClient() {
        WorldRenderEvents.AFTER_ENTITIES.register(context -> DiscoBallProjections.render(
                context.matrixStack(), context.camera(), context.frustum(),
                //? if >=1.21 {
                context.tickCounter().getGameTimeDeltaPartialTick(false)
                //?} else {
                /*context.tickDelta()
                *///?}
        ));
    }
}
