package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Locale;

/** Old registry IDs decode the old wall/tall states; block items now place the flat tabletop props. */
public final class PoliceTabletopWeaponBlock extends MultiBlockDecorationBlock {
    private enum Mount implements StringRepresentable {
        LEGACY(16), FLOOR(16), DESK(14.5), LOW_DESK(14), INSET_DESK(14.5);

        private final double surface;

        Mount(double surface) { this.surface = surface / 16; }
        @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
    }

    private static final EnumProperty<Mount> MOUNT = EnumProperty.create("mount", Mount.class);
    private static final Mount[] TABLETOP_MOUNTS = { Mount.FLOOR, Mount.DESK, Mount.LOW_DESK, Mount.INSET_DESK };
    // Saved layouts: 0 = compact/upright, 1–3 = diagonal sections. Both wide sections use PRIMARY.
    private static final int WIDE = 4;
    private static final IntegerProperty PART = IntegerProperty.create("part", 0, WIDE);

    public enum Design implements StringRepresentable {
        PISTOL(2, Shapes.or(box(5.06, 0, 5.72, 11.30, 1.09, 7.92),
                box(5.36, .01, 7.42, 7.15, 1.00, 8.65),
                box(4.70, .01, 8.62, 6.83, .95, 10.15),
                box(7.87, .23, 7.78, 8.19, .67, 8.56),
                box(6.60, .25, 8.51, 8.18, .64, 8.77)),
                contact(5.40, 7.17, 10.60, 7.63), false),
        RIFLE(3, Shapes.or(box(2.48, 0, 2.48, 4.95, 1.37, 4.95),
                box(3.03, .06, 3.17, 6.72, 1.34, 5.83),
                box(5.36, .15, 5.10, 7.86, 1.43, 7.61),
                box(5.60, 0, 6.70, 8.64, 1.55, 9.98),
                box(7.55, .14, 7.11, 10.19, 1.55, 10.17),
                box(8.60, .14, 9.21, 12.13, 1.38, 12.13),
                box(11.25, .28, 11.25, 13.52, 1.14, 13.52),
                box(3.94, .02, 7.19, 6.50, 1.17, 9.19),
                box(6.16, .14, 8.90, 8.30, 1.26, 11.68)),
                Shapes.or(contact(3.57, 3.58, 3.87, 3.88), contact(6.91, 8.23, 7.31, 8.69)), true);

        private static final double INSET_SCALE = .93;
        private static final double INSET_OFFSET = 2.73 / 16;
        private final int legacyShape;
        private final boolean insetDesk;
        private final VoxelShape[][] tabletopShapes = new VoxelShape[Mount.values().length][];
        private final VoxelShape[][] contactShapes = new VoxelShape[Mount.values().length][];

        Design(int legacyShape, VoxelShape shape, VoxelShape contacts, boolean insetDesk) {
            this.legacyShape = legacyShape;
            this.insetDesk = insetDesk;
            for (Mount mount : Mount.values()) {
                if (mount != Mount.LEGACY) {
                    boolean inset = mount == Mount.INSET_DESK && insetDesk;
                    VoxelShape outline = inset ? insetOnDesk(shape) : shape;
                    VoxelShape footing = inset ? insetOnDesk(contacts) : contacts;
                    tabletopShapes[mount.ordinal()] = RestaurantKitchenBlock.rotations(outline.move(0, mount.surface - 1, 0));
                    contactShapes[mount.ordinal()] = RestaurantKitchenBlock.rotations(footing.move(0, mount.surface, 0));
                }
            }
        }

        /** Match the compact model for counters whose raised strip crowds the tabletop. */
        private static VoxelShape insetOnDesk(VoxelShape shape) {
            VoxelShape result = Shapes.empty();
            double origin = (1 - INSET_SCALE) / 2;
            for (var b : shape.toAabbs()) {
                result = Shapes.or(result, Shapes.box(origin + b.minX * INSET_SCALE, b.minY,
                        origin + INSET_OFFSET + b.minZ * INSET_SCALE, origin + b.maxX * INSET_SCALE, b.maxY,
                        origin + INSET_OFFSET + b.maxZ * INSET_SCALE));
            }
            return result.optimize();
        }

        private static VoxelShape contact(double x0, double z0, double x1, double z1) {
            return box(x0, -1.0 / 64, z0, x1, 0, z1);
        }

        @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
    }

    private final Design design;

    public PoliceTabletopWeaponBlock(Design design, Properties properties) {
        super(properties);
        this.design = design;
        registerDefaultState(defaultBlockState().setValue(MOUNT, Mount.LEGACY).setValue(PART, 0));
    }

    @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        super.addPartProperties(builder);
        builder.add(MOUNT, PART);
    }

    private boolean legacyRack(BlockState state) { return design == Design.RIFLE && state.getValue(MOUNT) == Mount.LEGACY; }

    private boolean expanded(BlockState state) {
        return design == Design.RIFLE && state.getValue(MOUNT) != Mount.LEGACY && state.getValue(PART) > 0;
    }

    private boolean diagonal(BlockState state) {
        return expanded(state) && state.getValue(PART) != WIDE;
    }

    @Override protected int partCount(BlockState state) {
        if (diagonal(state)) return 3;
        return expanded(state) || legacyRack(state) ? 2 : 1;
    }

    @Override protected int partIndex(BlockState state) {
        if (diagonal(state)) return state.getValue(PART) - 1;
        return expanded(state) || legacyRack(state) ? super.partIndex(state) : 0;
    }

    @Override protected BlockState stateForPart(BlockState state, int index) {
        BlockState part = super.stateForPart(state, index);
        return diagonal(state) ? part.setValue(PART, index + 1) : part;
    }

    @Override protected Direction getExtensionDirection(BlockState state) {
        return expanded(state) ? state.getValue(FACING).getClockWise() : Direction.UP;
    }

    private static BlockPos rifleOffset(Direction facing, int part) {
        return switch (part) {
            case 1 -> BlockPos.ZERO.relative(facing);
            case 2 -> BlockPos.ZERO.relative(facing.getClockWise());
            default -> BlockPos.ZERO;
        };
    }

    @Override protected BlockPos partOffset(BlockState state, int index) {
        return diagonal(state) ? rifleOffset(state.getValue(FACING), index) : super.partOffset(state, index);
    }

    @Override protected Direction getPlacementFacing(BlockPlaceContext context) {
        return context.getHorizontalDirection();
    }

    @Override protected BlockState getPlacementState(BlockPlaceContext context) {
        BlockState state = super.getPlacementState(context);
        LevelReader level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        if (design == Design.PISTOL) return fitTabletop(state, level, pos);
        BlockState wide = state.setValue(MOUNT, Mount.FLOOR).setValue(PART, WIDE);
        BlockPos partner = pos.relative(getExtensionDirection(wide));
        for (Mount mount : TABLETOP_MOUNTS) {
            if (mount == Mount.INSET_DESK) continue; // The full-width display has no inset variant.
            BlockState candidate = wide.setValue(MOUNT, mount);
            if (fitsExpandedPart(candidate, level, pos) && fitsExpandedPart(stateForPart(candidate, 1), level, partner)) {
                return candidate;
            }
        }
        return null;
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        if (!expanded(state) || mirror == Mirror.NONE) return super.mirror(state, mirror);
        Direction reflectedRight = mirror.mirror(state.getValue(FACING).getClockWise());
        if (!diagonal(state)) return state.setValue(FACING, reflectedRight.getCounterClockWise());
        // Reflection exchanges the two arms of the old diagonal footprint.
        int part = partIndex(state);
        return stateForPart(state.setValue(FACING, reflectedRight), part == 0 ? 0 : 3 - part);
    }

    private static RifleShapes rifleShapes(BlockState state) {
        return state.getValue(PART) == WIDE ? RifleShapes.STRAIGHT : RifleShapes.DIAGONAL;
    }

    private boolean fitsExpandedPart(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos below = pos.below();
        if (!level.hasChunkAt(below)) return false;
        VoxelShape support = level.getBlockState(below).getCollisionShape(level, below);
        int mount = state.getValue(MOUNT).ordinal(), part = partIndex(state), turn = RestaurantKitchenBlock.turn(state);
        RifleShapes shapes = rifleShapes(state);
        return !Shapes.joinIsNotEmpty(shapes.contact[mount][part][turn], support, BooleanOp.ONLY_FIRST)
                && !Shapes.joinIsNotEmpty(shapes.outline[mount][part][turn].move(0, 1, 0), support, BooleanOp.AND);
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (DecorationSupport.isPlaced(state, level, pos) || legacyRack(state) && !state.getValue(PRIMARY)) return true;
        if (expanded(state)) return fitsExpandedPart(state, level, pos);
        Mount mount = state.getValue(MOUNT);
        if (mount != Mount.LEGACY) {
            Mount fitted = tabletopMount(state, level, pos);
            return fitted != null && fitted.surface == mount.surface;
        }
        Direction support = design == Design.RIFLE ? Direction.DOWN
                : state.getValue(FACING).getOpposite();
        return GymEquipmentBlock.supported(level, pos.relative(support), support.getOpposite());
    }

    private BlockState fitTabletop(BlockState state, LevelReader level, BlockPos pos) {
        Mount mount = tabletopMount(state, level, pos);
        // A raised desk edge can obstruct one direction of the diagonal placement.
        if (mount == null && design == Design.RIFLE) {
            state = state.setValue(FACING, state.getValue(FACING).getOpposite());
            mount = tabletopMount(state, level, pos);
        }
        return mount == null ? null : state.setValue(MOUNT, mount);
    }

    private Mount tabletopMount(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos below = pos.below();
        if (!level.hasChunkAt(below)) return null;
        VoxelShape support = level.getBlockState(below).getCollisionShape(level, below);
        if (support.isEmpty()) return null;
        int turn = RestaurantKitchenBlock.turn(state);
        // Use the resting surfaces. The corners of the diagonal model's bounding box
        // are empty, and the thin ends can overhang an inset furniture top.
        for (Mount mount : TABLETOP_MOUNTS) {
            if (mount == Mount.INSET_DESK && !design.insetDesk) continue;
            int index = mount.ordinal();
            VoxelShape contact = design.contactShapes[index][turn];
            if (!Shapes.joinIsNotEmpty(contact, support, BooleanOp.ONLY_FIRST)
                    && !Shapes.joinIsNotEmpty(design.tabletopShapes[index][turn].move(0, 1, 0), support, BooleanOp.AND)) {
                return mount;
            }
        }
        return null;
    }

    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                            LevelAccessor level, BlockPos pos, BlockPos otherPos) {
        if (expanded(state)) {
            int partner = adjacentRiflePart(state, side);
            if (partner >= 0 && neighbor != stateForPart(state, partner)
                    && !isRemovingLinkedStructure(state, level, pos)) return Blocks.AIR.defaultBlockState();
            if (side == Direction.DOWN && level.hasChunkAt(otherPos) && !fitsExpandedPart(state, level, pos)) {
                return Blocks.AIR.defaultBlockState();
            }
            return super.updateShape(state, side, neighbor, level, pos, otherPos);
        }
        if (legacyRack(state) && side == (state.getValue(PRIMARY) ? Direction.UP : Direction.DOWN)
                && neighbor != stateForPart(state, 1 - partIndex(state))
                && !isRemovingLinkedStructure(state, level, pos)) return Blocks.AIR.defaultBlockState();
        if (side == Direction.DOWN && state.getValue(MOUNT) != Mount.LEGACY && level.hasChunkAt(otherPos)) {
            BlockState fitted = fitTabletop(state, level, pos);
            return fitted == null ? Blocks.AIR.defaultBlockState() : fitted;
        }
        return super.updateShape(state, side, neighbor, level, pos, otherPos);
    }

    private int adjacentRiflePart(BlockState state, Direction side) {
        Direction forward = state.getValue(FACING);
        Direction right = forward.getClockWise();
        if (!diagonal(state)) {
            boolean primary = state.getValue(PRIMARY);
            return side == (primary ? right : right.getOpposite()) ? (primary ? 1 : 0) : -1;
        }
        return switch (partIndex(state)) {
            case 1 -> side == forward.getOpposite() ? 0 : -1;
            case 2 -> side == right.getOpposite() ? 0 : -1;
            default -> side == forward ? 1 : side == right ? 2 : -1;
        };
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        Mount mount = state.getValue(MOUNT);
        if (expanded(state)) return rifleShapes(state).outline[mount.ordinal()][partIndex(state)][RestaurantKitchenBlock.turn(state)];
        return mount != Mount.LEGACY ? design.tabletopShapes[mount.ordinal()][RestaurantKitchenBlock.turn(state)]
                : PoliceArmoryShapes.get(design.legacyShape, legacyRack(state) ? partIndex(state) : 0, state);
    }

    private static final class RifleShapes {
        private final VoxelShape[][][] outline;
        private final VoxelShape[][][] contact;

        private static final RifleShapes STRAIGHT = new RifleShapes(Shapes.or(
                box(4.74, 0, 6.25, 8.98, 1.28, 8.48),
                box(8.98, .22, 6.60, 10.66, 1.12, 7.78),
                box(10.66, 0, 5.89, 15.82, 1.34, 8.17),
                box(10.45, .18, 7.62, 12.40, 1.17, 10.03),
                box(12.04, .40, 8.73, 14.22, .94, 8.94),
                box(13.82, .12, 7.88, 15.88, 1.24, 10.15),
                box(15.82, 0, 5.95, 23.91, 1.28, 7.77),
                box(23.91, .17, 6.56, 27.26, 1.17, 7.64)),
                Shapes.or(Design.contact(4.85, 7.01, 5.10, 7.48), Design.contact(19.1, 6.87, 21.2, 7.33)),
                BlockPos.ZERO, BlockPos.ZERO.east());

        private static final RifleShapes DIAGONAL = new RifleShapes(Shapes.or(
                    box(1.14, 0, -1.46, 2.76, 1.29, -.65),
                    box(.54, 0, -.65, 3.32, 1.29, 0),
                    box(.59, 0, 0, 4.37, 1.29, 1.05),
                    box(1.70, .06, 1.05, 5.32, 1.26, 2),
                    box(2.65, .06, 2, 6.56, 1.26, 3.15),
                    box(4.11, .06, 3.15, 7.61, 1.34, 4.35),
                    box(4.30, 0, 4.35, 8.96, 1.34, 5.70),
                    box(4.32, 0, 5.70, 10.36, 1.34, 7.10),
                    box(5.72, 0, 7.10, 11.62, 1.34, 8.50),
                    box(6.97, 0, 8.50, 12.62, 1.34, 9.50),
                    box(7.89, .13, 9.50, 13.72, 1.30, 10.60),
                    box(11.67, .14, 10.60, 14.72, 1.30, 11.60),
                    box(12.67, .14, 11.60, 15.03, 1.30, 12.65),
                    box(13.72, .14, 12.65, 16.13, 1.30, 13.75),
                    box(15.37, .27, 13.75, 17.10, 1.07, 14.55),
                    box(16.17, .27, 14.55, 17.45, 1.07, 15.45)),
                Shapes.or(Design.contact(1.74, -.62, 2.04, -.36), Design.contact(7.68, 6.70, 7.98, 6.88)),
                BlockPos.ZERO, BlockPos.ZERO.north(), BlockPos.ZERO.east());

        private RifleShapes(VoxelShape silhouette, VoxelShape resting, BlockPos... offsets) {
            outline = new VoxelShape[Mount.values().length][offsets.length][];
            contact = new VoxelShape[Mount.values().length][offsets.length][];
            for (int part = 0; part < offsets.length; part++) {
                BlockPos offset = offsets[part];
                double x = offset.getX(), z = offset.getZ();
                VoxelShape cell = Shapes.box(x, -1, z, x + 1, 1, z + 1);
                VoxelShape section = Shapes.join(silhouette, cell, BooleanOp.AND).move(-x, 0, -z);
                VoxelShape footing = Shapes.join(resting, cell, BooleanOp.AND).move(-x, 0, -z);
                for (Mount mount : TABLETOP_MOUNTS) {
                    outline[mount.ordinal()][part] = RestaurantKitchenBlock.rotations(section.move(0, mount.surface - 1, 0));
                    contact[mount.ordinal()][part] = RestaurantKitchenBlock.rotations(footing.move(0, mount.surface, 0));
                }
            }
        }
    }

    //? if >=1.21 {
    public static final MapCodec<PoliceTabletopWeaponBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((PoliceTabletopWeaponBlock block) -> block.design),
            propertiesCodec()).apply(instance, PoliceTabletopWeaponBlock::new));
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
