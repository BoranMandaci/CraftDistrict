package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
//? if >=1.21 {
import net.minecraft.world.item.Item;
//?} else {
/*import net.minecraft.world.level.BlockGetter;
*///?}
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;

import java.util.List;
import java.util.Locale;

/** An upright cabinet whose two block states carry the artwork selection. */
public final class ClassicArcadeBlock extends GameFixtureBlock {
    public enum Theme implements StringRepresentable {
        STARLINE_RELAY, LANTERN_MAZE, RIVET_RUMBLE, MIDNIGHT_APEX, PRISM_PARCEL,
        EMBER_VAULT, PULSE_CIRCUIT, BACKCOURT_RALLY;

        @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }

        public Component title() {
            return Component.translatable("screen.craftdistrict.arcade_theme." + getSerializedName());
        }
    }

    public static final EnumProperty<Theme> THEME = EnumProperty.create("theme", Theme.class);

    public ClassicArcadeBlock(Properties properties) {
        super(GameFixtureShapes.CLASSIC_ARCADE, properties);
        registerDefaultState(defaultBlockState().setValue(THEME, Theme.STARLINE_RELAY));
    }

    @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        super.addPartProperties(builder);
        builder.add(THEME);
    }

    public boolean setTheme(Level level, BlockPos origin, BlockState before, Theme theme) {
        if (level.isClientSide || !before.is(this) || !before.getValue(PRIMARY)
                || !isStructureComplete(before, level, origin)) return false;
        if (before.getValue(THEME) == theme) return true;

        BlockState after = before.setValue(THEME, theme);
        // Install both states before the client sees the new artwork.
        if (!DoorStateUpdates.commit(level,
                new BlockPos[]{origin, origin.above()},
                new BlockState[]{before, stateForPart(before, 1)},
                new BlockState[]{after, stateForPart(after, 1)}, false)) return false;

        level.playSound(null, origin.above(), SoundEvents.NOTE_BLOCK_BIT.value(), SoundSource.BLOCKS, .75F, 1.3F);
        return true;
    }

    @Override public void appendHoverText(ItemStack stack,
            //? if >=1.21 {
            Item.TooltipContext context,
            //?} else {
            /*BlockGetter context,
            *///?}
            List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.craftdistrict.classic_arcade_machine.theme").withStyle(ChatFormatting.GRAY));
    }

    //? if >=1.21 {
    public static final MapCodec<ClassicArcadeBlock> CODEC = simpleCodec(ClassicArcadeBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
