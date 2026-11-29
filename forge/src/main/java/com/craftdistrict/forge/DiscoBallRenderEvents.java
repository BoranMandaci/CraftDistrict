package com.craftdistrict.forge;

import com.craftdistrict.CraftDistrict;
import com.craftdistrict.client.DiscoBallProjections;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CraftDistrict.MOD_ID, value = Dist.CLIENT)
public final class DiscoBallRenderEvents {
    @SubscribeEvent public static void render(RenderLevelStageEvent event) {
        if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_BLOCK_ENTITIES) {
            DiscoBallProjections.render(event.getPoseStack(), event.getCamera(), event.getFrustum(), event.getPartialTick());
        }
    }
}
