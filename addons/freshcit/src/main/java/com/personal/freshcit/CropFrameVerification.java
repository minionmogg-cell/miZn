package com.personal.freshcit;

import com.personal.mizunocraft.ModelShapeBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

/** Opt-in real server interactions, persistence and no-duplicate-drop checks. */
final class CropFrameVerification {
    private static void check(boolean condition, String message) {
        if (!condition) throw new IllegalStateException("Crop frame: " + message);
    }
    static void verify(ServerLevel level) {
        BlockPos pos = new BlockPos(level.getSharedSpawnPos().getX(), 200, level.getSharedSpawnPos().getZ());
        var previous = level.getBlockState(pos);
        var soilBefore = level.getBlockState(pos.below());
        var aboveBefore = level.getBlockState(pos.above());
        var player = FakePlayerFactory.getMinecraft(level);
        var oldPosition = player.position();
        var oldHand = player.getMainHandItem().copy();
        var oldMode = player.gameMode.getGameModeForPlayer();
        var area = new AABB(pos).inflate(1);
        try {
            player.gameMode.changeGameModeForPlayer(GameType.SURVIVAL);
            player.setPos(pos.getX() + .5, pos.getY(), pos.getZ() + 1.5);
            level.setBlock(pos.below(), Blocks.DIRT.defaultBlockState(), 3);
            var block = BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath(FreshCitAddon.MODID, "crop_frame_1"));
            level.setBlock(pos, block.defaultBlockState(), 3);
            check(level.getBlockEntity(pos) instanceof CropFrameBlockEntity, "block entity not created");
            var frame = (CropFrameBlockEntity) level.getBlockEntity(pos);
            player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.IRON_HOE));
            click(level, player, pos);
            check(level.getBlockState(pos.below()).is(Blocks.FARMLAND), "hoe did not till under frame");
            check(player.getMainHandItem().getDamageValue() == 1, "hoe durability");
            check(level.getBlockState(pos.below()).canSurvive(level, pos.below()), "frame blocks farmland survival");
            level.getBlockState(pos.below()).randomTick(level, pos.below(), RandomSource.create(1));
            check(level.getBlockState(pos.below()).is(Blocks.FARMLAND), "dry farmland reverted beneath frame");
            player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.WHEAT_SEEDS, 2));
            click(level, player, pos);
            check(frame.cropState().is(Blocks.WHEAT) && player.getMainHandItem().getCount() == 1, "plant/consume seed");
            click(level, player, pos);
            check(player.getMainHandItem().getCount() == 1, "double planting consumed seed");
            var tag = frame.getUpdateTag(level.registryAccess());
            var restored = new CropFrameBlockEntity(pos, level.getBlockState(pos));
            restored.loadAdditional(tag, level.registryAccess());
            check(restored.cropState().equals(frame.cropState()), "saved crop did not roundtrip");
            check(frame.getUpdatePacket() != null && tag.getString("Crop").equals("minecraft:wheat"), "missing crop synchronization");
            level.setBlock(pos, level.getBlockState(pos).setValue(ModelShapeBlock.YAW, 3), 3);
            check(level.getBlockEntity(pos) == frame && frame.cropState().is(Blocks.WHEAT), "rotation lost crop");
            player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.BONE_MEAL, 16));
            click(level, player, pos);
            check(player.getMainHandItem().getCount() == 15 && !frame.cropState().equals(Blocks.WHEAT.defaultBlockState()), "bone meal");
            while (frame.canGrow()) frame.fertilize(RandomSource.create(7));
            check(frame.mature(), "crop did not mature");
            player.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
            click(level, player, pos);
            check(frame.isEmpty() && level.getBlockState(pos).getBlock() == block, "harvest removed frame");
            int drops = level.getEntitiesOfClass(ItemEntity.class, area).size();
            check(drops > 0, "harvest had no loot");
            frame.dropCrop(level);
            check(level.getEntitiesOfClass(ItemEntity.class, area).size() == drops, "duplicate harvest drops");
            for (var seed : new net.minecraft.world.item.Item[]{Items.WHEAT_SEEDS, Items.BEETROOT_SEEDS, Items.CARROT, Items.POTATO}) {
                var stack = new ItemStack(seed, 2);
                check(frame.plant(stack, false) && stack.getCount() == 1, "unsupported vanilla crop " + seed);
                frame.dropCrop(level);
            }
            check(frame.plant(new ItemStack(Items.WHEAT_SEEDS), true), "replant");
            level.setBlock(pos.below(), Blocks.FARMLAND.defaultBlockState().setValue(FarmBlock.MOISTURE, 7), 3);
            level.setBlock(pos.above(), Blocks.AIR.defaultBlockState(), 3);
            for (int i = 0; i < 2000 && !frame.mature(); i++) frame.randomGrow(level, RandomSource.create(i));
            check(frame.mature(), "natural random growth");
            level.setBlock(pos.below(), Blocks.STONE.defaultBlockState(), 3);
            check(frame.isEmpty(), "soil removal retained crop");
            check(!frame.plant(new ItemStack(Items.WHEAT_SEEDS), false), "planting on stone");
            level.setBlock(pos.below(), Blocks.FARMLAND.defaultBlockState(), 3);
            check(frame.plant(new ItemStack(Items.WHEAT_SEEDS), true), "plant before break");
            int beforeBreak = level.getEntitiesOfClass(ItemEntity.class, area).size();
            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
            check(level.getEntitiesOfClass(ItemEntity.class, area).size() > beforeBreak, "breaking frame lost seed");
            org.slf4j.LoggerFactory.getLogger(FreshCitAddon.MODID).info("CROP_FRAME_VERIFIED: hoe, seeds, farmland, growth, harvest, yaw, NBT, packets and break drops");
        } finally {
            level.getEntitiesOfClass(ItemEntity.class, area).forEach(ItemEntity::discard);
            level.setBlock(pos, previous, 3);
            level.setBlock(pos.below(), soilBefore, 3);
            level.setBlock(pos.above(), aboveBefore, 3);
            player.setItemInHand(InteractionHand.MAIN_HAND, oldHand);
            player.setPos(oldPosition.x, oldPosition.y, oldPosition.z);
            player.gameMode.changeGameModeForPlayer(oldMode);
        }
    }
    private static void click(ServerLevel level, net.minecraft.server.level.ServerPlayer player, BlockPos pos) {
        var hit = new BlockHitResult(new Vec3(pos.getX() + .5, pos.getY() - .0625, pos.getZ() + .5), Direction.UP, pos.below(), false);
        var event = new PlayerInteractEvent.RightClickBlock(player, InteractionHand.MAIN_HAND, pos.below(), hit);
        CropFrameEvents.interact(event);
        check(event.isCanceled(), "centre interaction not handled");
    }
}
