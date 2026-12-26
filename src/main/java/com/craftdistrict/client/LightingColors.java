package com.craftdistrict.client;

import com.craftdistrict.network.LightDyeNetworking;
import com.craftdistrict.lighting.LightControls;
import net.minecraft.world.level.block.state.BlockState;
import com.craftdistrict.registry.DecorationCollection;
import com.craftdistrict.registry.CraftDistrictBlocks;
import dev.architectury.event.events.client.ClientPlayerEvent;
import dev.architectury.registry.client.rendering.ColorHandlerRegistry;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;

/** Vanilla quad tinting only; the ordinary Minecraft light engine is unchanged. */
public final class LightingColors {
    // Render workers only read immutable chunk palettes; packets publish a new copy.
    private static final Map<ResourceLocation, ConcurrentHashMap<Long, Long2ByteOpenHashMap>> COLORS = new ConcurrentHashMap<>();
    private static volatile long paletteRevision;
    // Mesh workers usually tint many adjacent quads in one chunk. Keep only one
    // immutable palette per thread, never a level/player or a dimension-wide map.
    private static final class TintChunk {
        ResourceLocation dimension;
        long chunk, revision = -1;
        Long2ByteOpenHashMap colors;
    }
    private static final ThreadLocal<TintChunk> TINT_CHUNK = ThreadLocal.withInitial(TintChunk::new);
    private static final int[] DYE_RGB = new int[16];
    private static final int[] DIMMED_DYE_RGB = new int[DYE_RGB.length];
    static {
        // Saved/network colors are vanilla IDs 0..15; mods may extend the DyeColor enum.
        for (int id = 0; id < DYE_RGB.length; id++) {
            DyeColor dye = DyeColor.byId(id);
            //? if >=1.21 {
            int rgb = dye.getTextureDiffuseColor();
            //?} else {
            /*float[] channels = dye.getTextureDiffuseColors();
            int rgb = Math.round(channels[0]*255) << 16 | Math.round(channels[1]*255) << 8 | Math.round(channels[2]*255);
            *///?}
            DYE_RGB[id] = rgb;
            DIMMED_DYE_RGB[id] = dim(rgb);
        }
    }
    private LightingColors() { }

    public static void init() {
        Block[] tintable = Stream.concat(DecorationCollection.LIGHTING.items().stream()
                .map(item -> ((BlockItem)item).getBlock()),
                Stream.of(CraftDistrictBlocks.Hospital.SURGICAL_LIGHT.get(), CraftDistrictBlocks.Hotel.BEDSIDE_LAMP.get(),
                        CraftDistrictBlocks.Hotel.READING_LIGHT.get(), CraftDistrictBlocks.Hotel.SINGLE_BED.get(),
                        CraftDistrictBlocks.Hotel.DOUBLE_BED.get(),
                        CraftDistrictBlocks.Restaurant.TABLECLOTH_MODULAR_TABLE.get(), CraftDistrictBlocks.Game.BOWLING_BALL.get(),
                        CraftDistrictBlocks.Game.BOWLING_BALL_RETURN.get(),
                        CraftDistrictBlocks.Sports.STADIUM_SEAT.get(), CraftDistrictBlocks.Sports.VIP_STADIUM_SEAT.get(),
                        CraftDistrictBlocks.Sports.DUGOUT_SEAT.get(),
                        CraftDistrictBlocks.Factory.METAL_DRUM.get())).toArray(Block[]::new);
        ColorHandlerRegistry.registerBlockColors((state, level, pos, tint) -> {
            // Terrain debris asks for tint index zero, independent of the rendered quad tint.
            if (tint == 0 && state.getBlock() instanceof com.craftdistrict.block.StadiumSeatBlock seat)
                tint = 0x1000000 | seat.defaultColor();
            return color(state, tint, level == null || pos == null || tint < 0 || (tint & 0x1000000) == 0
                    || (tint & 0x4000000) != 0 ? -1 : dye(pos));
        }, tintable);
        ColorHandlerRegistry.registerItemColors((stack, tint) -> color(tint, -1), tintable);
        LightDyeNetworking.receiveWith(LightingColors::receive);
        ClientPlayerEvent.CLIENT_PLAYER_QUIT.register(player -> clear());
    }
    public static void clear() { COLORS.clear(); paletteRevision++; TINT_CHUNK.remove(); }

    private static int dye(BlockPos pos) {
        var level = Minecraft.getInstance().level;
        if (level == null) return -1;
        ResourceLocation dimension = level.dimension().location();
        long chunk = ChunkPos.asLong(pos.getX() >> 4, pos.getZ() >> 4);
        long revision = paletteRevision;
        TintChunk cached = TINT_CHUNK.get();
        if (cached.revision != revision || cached.chunk != chunk || !dimension.equals(cached.dimension)) {
            var palettes = COLORS.get(dimension);
            cached.colors = palettes == null ? null : palettes.get(chunk);
            cached.dimension = dimension; cached.chunk = chunk; cached.revision = revision;
        }
        return cached.colors == null ? -1 : cached.colors.get(pos.asLong());
    }

    /** Use the server-synchronized brightness stage, never an independent client animation clock. */
    public static int color(BlockState state, int tint, int dye) {
        int rgb = color(tint, dye);
        if (tint < 0 || (tint & 0x1000000) == 0 || !state.hasProperty(LightControls.EFFECT) || !state.getValue(LightControls.LIT)
                || (tint & 0x2000000) != 0) return rgb;
        int level = state.getValue(LightControls.EFFECT).level;
        if (level == 15) return rgb;
        return 0xFF000000 | ((rgb >> 16 & 255) * level / 15) << 16
                | ((rgb >> 8 & 255) * level / 15) << 8 | (rgb & 255) * level / 15;
    }

    public static int color(int tint, int dye) {
        if (tint < 0 || (tint & 0x1000000) == 0) return -1;
        int rgb = tint & 0xFFFFFF;
        // Warning/sign faces keep their original multicolor artwork, even if a stale palette exists.
        if ((tint & 0x4000000) == 0 && dye >= 0 && dye <= 15) {
            return 0xFF000000 | ((tint & 0x2000000) != 0 ? DIMMED_DYE_RGB[dye] : DYE_RGB[dye]);
        }
        if ((tint & 0x2000000) != 0) rgb = dim(rgb);
        return 0xFF000000 | rgb;
    }

    private static int dim(int rgb) {
        return (int)((rgb >> 16 & 255)*.30) << 16 | (int)((rgb >> 8 & 255)*.30) << 8 | (int)((rgb & 255)*.30);
    }

    public static void receive(LightDyeNetworking.Palette packet) {
        var dimension = COLORS.get(packet.dimension());
        long key = ChunkPos.asLong(packet.x(), packet.z());
        var previous = dimension == null ? null : dimension.get(key);
        var chunk = packet.reset() || previous == null ? new Long2ByteOpenHashMap() : previous.clone();
        chunk.defaultReturnValue((byte)-1);
        for (var entry : packet.colors()) {
            if (entry.dye() < 0) chunk.remove(entry.pos());
            else chunk.put(entry.pos(), (byte)entry.dye());
        }
        // Re-sent snapshots and no-op deltas do not invalidate worker palettes or section meshes.
        if (previous == null ? chunk.isEmpty() : previous.equals(chunk)) return;
        if (dimension == null) dimension = COLORS.computeIfAbsent(packet.dimension(), ignored -> new ConcurrentHashMap<>());
        if (chunk.isEmpty()) dimension.remove(key);else dimension.put(key, chunk);
        if (dimension.isEmpty()) COLORS.remove(packet.dimension());
        paletteRevision++;
        Minecraft client = Minecraft.getInstance();
        if (client.level == null || !client.level.dimension().location().equals(packet.dimension())) return;
        LongOpenHashSet sections = new LongOpenHashSet();
        if (packet.reset() && previous != null)
            for (long pos : previous.keySet()) if (previous.get(pos) != chunk.get(pos)) dirtySections(sections, pos);
        for (var entry : packet.colors())
            if ((previous == null ? -1 : previous.get(entry.pos())) != chunk.get(entry.pos())) dirtySections(sections, entry.pos());
        for (long section : sections)
            client.levelRenderer.setSectionDirty(SectionPos.x(section), SectionPos.y(section), SectionPos.z(section));
    }

    private static void dirtySections(LongOpenHashSet sections, long pos) {
        int x = BlockPos.getX(pos), y = BlockPos.getY(pos), z = BlockPos.getZ(pos);
        // Preserve vanilla's one-block border for neighboring faces, but invalidate each section once per packet.
        for (int sx = (x - 1) >> 4; sx <= (x + 1) >> 4; sx++)
            for (int sy = (y - 1) >> 4; sy <= (y + 1) >> 4; sy++)
                for (int sz = (z - 1) >> 4; sz <= (z + 1) >> 4; sz++) sections.add(SectionPos.asLong(sx, sy, sz));
    }

    public static void forget(ChunkPos pos) {
        var level = Minecraft.getInstance().level;
        if (level == null) return;
        var dimension = COLORS.get(level.dimension().location());
        if (dimension != null && dimension.remove(pos.toLong()) != null) {
            if (dimension.isEmpty()) COLORS.remove(level.dimension().location());
            paletteRevision++;
        }
    }
}
