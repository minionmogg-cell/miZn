package com.personal.mizunocraft;

import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.BlockItem;
import net.minecraft.tags.TagKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

/** Builds the material -> price -> block index in memory. No per-block recipes
 * are generated; the server validates the selected registry id at craft time. */
public final class DecorWorkbenchCatalog {
    public enum Material { LEAVES, WOOL, PLANKS, GLASS, STONE, OTHER }
    private static final Map<ResourceLocation, Integer> PRICES = new ConcurrentHashMap<>();
    private DecorWorkbenchCatalog() { }

    public static int price(BlockState state) {
        AABB b = state.getShape(null, net.minecraft.core.BlockPos.ZERO).bounds();
        double volume = Math.max(1, b.getXsize() * 16 * b.getYsize() * 16 * b.getZsize() * 16);
        int result = volume <= DecorWorkbenchConfig.smallModelMax ? 1
                : volume <= DecorWorkbenchConfig.mediumModelMax ? 2 : 3;
        PRICES.put(BuiltInRegistries.BLOCK.getKey(state.getBlock()), result);
        return result;
    }

    public static Material material(ResourceLocation id) {
        String n = id.getPath().toLowerCase(Locale.ROOT);
        if (n.contains("leaf") || n.contains("leaves") || n.contains("vine")) return Material.LEAVES;
        if (n.contains("wool") || n.contains("carpet") || n.contains("cloth")) return Material.WOOL;
        if (n.contains("plank") || n.contains("wood") || n.contains("oak") || n.contains("spruce")) return Material.PLANKS;
        if (n.contains("glass") || n.contains("window")) return Material.GLASS;
        if (n.contains("stone") || n.contains("brick") || n.contains("cobble")) return Material.STONE;
        return Material.OTHER;
    }

    public static void report(ServerPlayer player) {
        player.sendSystemMessage(net.minecraft.network.chat.Component.literal(
                "MizunoCraft decor prices: small ≤ " + DecorWorkbenchConfig.smallModelMax
                        + ", medium ≤ " + DecorWorkbenchConfig.mediumModelMax + ", large = 3"
                        + "; foliage cost = " + DecorWorkbenchConfig.foliageInputCount));
    }

    /** The only server entry point used by a future menu packet. The packet may
     * contain a block id, but never a client supplied output stack or count. */
    public static boolean craft(ServerPlayer player, BlockPos workbench, ResourceLocation selected) {
        if (!(player.level() instanceof ServerLevel level)
                || player.distanceToSqr(workbench.getX() + .5, workbench.getY() + .5, workbench.getZ() + .5) > 36
                || !(level.getBlockState(workbench).getBlock() instanceof DecorWorkbenchBlock)) return false;
        Block result = BuiltInRegistries.BLOCK.get(selected);
        if (result == null || result == net.minecraft.world.level.block.Blocks.AIR
                || result.asItem() == net.minecraft.world.item.Items.AIR) return false;
        Material category = material(selected);
        if (category == Material.OTHER || !enabled(category)) return false;
        int cost = category == Material.LEAVES ? DecorWorkbenchConfig.foliageInputCount : price(result.defaultBlockState());
        TagKey<net.minecraft.world.item.Item> tag = TagKey.create(Registries.ITEM,
                ResourceLocation.fromNamespaceAndPath(MizunoCraft.MODID, "decor_materials"));
        for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) {
            ItemStack in = player.getInventory().getItem(slot);
            if (in.is(tag) && in.getCount() >= cost) {
                ItemStack out = new ItemStack(result.asItem());
                if (!player.getInventory().add(out)) return false;
                in.shrink(cost);
                return true;
            }
        }
        return false;
    }

    private static boolean enabled(Material category) {
        return switch (category) {
            case LEAVES -> DecorWorkbenchConfig.leaves;
            case WOOL -> DecorWorkbenchConfig.wool;
            case PLANKS -> DecorWorkbenchConfig.planks;
            case GLASS -> DecorWorkbenchConfig.glass;
            case STONE -> DecorWorkbenchConfig.stone;
            case OTHER -> false;
        };
    }
}
