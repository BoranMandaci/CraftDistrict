package com.craftdistrict.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.renderer.v1.RendererAccess;
import net.fabricmc.fabric.api.renderer.v1.material.BlendMode;
import net.fabricmc.fabric.api.renderer.v1.model.ForwardingBakedModel;
import net.fabricmc.fabric.api.renderer.v1.render.RenderContext;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.BlockModelRotation;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Supplier;

/** Fabric applies the glass layer to the same baked parts used by the Forge model loaders. */
public final class TestTubeRackModels implements ClientModInitializer {
    private static final ResourceLocation RACK = ResourceLocation.tryParse("craftdistrict:test_tube_rack");
    private static final ResourceLocation GLASS = ResourceLocation.tryParse("craftdistrict:block/school/test_tube_rack_glass");
    //? if >=1.21 {
    private static final ModelResourceLocation ITEM = ModelResourceLocation.inventory(RACK);
    //?} else {
    /*private static final ModelResourceLocation ITEM = new ModelResourceLocation(RACK, "inventory");
    *///?}

    @Override public void onInitializeClient() {
        ModelLoadingPlugin.register(plugin -> plugin.modifyModelAfterBake().register((model, context) -> {
            if (model == null) return null;
            //? if >=1.21 {
            if (GLASS.equals(context.resourceId())) return new GlassLayer(model);
            boolean inventory = ITEM.equals(context.topLevelId());
            //?} else {
            /*if (GLASS.equals(context.id())) return new GlassLayer(model);
            boolean inventory = ITEM.equals(context.id());
            *///?}
            if (!inventory) return model;
            BakedModel glass = context.baker().bake(GLASS, BlockModelRotation.X0_Y0);
            return glass == null ? model : new RackItem(model, glass);
        }));
    }

    private static final class GlassLayer extends ForwardingBakedModel {
        private final RenderContext.QuadTransform useGlass;

        GlassLayer(BakedModel model) {
            //? if >=1.21 {
            super(model);
            //?} else {
            /*wrapped = model;
            *///?}
            var material = RendererAccess.INSTANCE.getRenderer().materialFinder()
                    .blendMode(BlendMode.TRANSLUCENT).ambientOcclusion(TriState.FALSE).find();
            useGlass = quad -> {
                quad.material(material);
                return true;
            };
        }

        @Override public boolean isVanillaAdapter() { return false; }

        @Override public void emitBlockQuads(BlockAndTintGetter level, BlockState state, BlockPos pos,
                                             Supplier<RandomSource> random, RenderContext context) {
            context.pushTransform(useGlass);
            try {
                super.emitBlockQuads(level, state, pos, random, context);
            } finally {
                context.popTransform();
            }
        }

        @Override public void emitItemQuads(ItemStack stack, Supplier<RandomSource> random, RenderContext context) {
            context.pushTransform(useGlass);
            try {
                super.emitItemQuads(stack, random, context);
            } finally {
                context.popTransform();
            }
        }
    }

    private static final class RackItem extends ForwardingBakedModel {
        private final BakedModel glass;

        RackItem(BakedModel model, BakedModel glass) {
            //? if >=1.21 {
            super(model);
            //?} else {
            /*wrapped = model;
            *///?}
            this.glass = glass;
        }

        @Override public boolean isVanillaAdapter() { return false; }

        @Override public void emitItemQuads(ItemStack stack, Supplier<RandomSource> random, RenderContext context) {
            super.emitItemQuads(stack, random, context);
            glass.emitItemQuads(stack, random, context);
        }
    }
}
