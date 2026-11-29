package com.craftdistrict.neoforge;

import com.craftdistrict.CraftDistrict;
import com.craftdistrict.client.DiscoBallProjections;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

@EventBusSubscriber(modid = CraftDistrict.MOD_ID, value = Dist.CLIENT)
public final class DiscoBallRenderEvents {
    @SubscribeEvent public static void render(RenderLevelStageEvent event) {
        if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_BLOCK_ENTITIES) {
            DiscoBallProjections.render(event.getPoseStack(), event.getCamera(), event.getFrustum(),
                    event.getPartialTick().getGameTimeDeltaPartialTick(false));
        }
    }
}
