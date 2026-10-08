package com.personal.mizunocraft;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/** Selection and collision shapes generated from the block model elements. */
public class ModelShapeBlock extends Block {
    public static final IntegerProperty YAW = IntegerProperty.create("yaw", 0, 7);
    private final String shapeId;
    private final boolean passThrough;
    private volatile ShapeSpec shape;

    public ModelShapeBlock(String id, BlockBehaviour.Properties properties) {
        super((id.contains("torch") ? properties.lightLevel(state -> 14) : properties)
                .noOcclusion().sound(SoundType.WOOD));
        this.shapeId = id;
        this.passThrough = FoliageIds.contains(id) || FlatIds.contains(id)
                || (VineDrawerIds.contains(id) && id.contains("vine"));
        registerDefaultState(stateDefinition.any().setValue(YAW, 0));
    }

    /** Register a shape owned by an addon without adding it to the generated core catalog. */
    public static void registerExternalShape(String id, double[][] boxes, int modelX, int modelY, boolean passable) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Shape ID is blank");
        if (boxes == null || boxes.length == 0) throw new IllegalArgumentException("Shape boxes are empty: " + id);
        for (double[] box : boxes) {
            if (box == null || box.length != 6) throw new IllegalArgumentException("Shape box must have six coordinates: " + id);
        }
        ShapeCatalog.registerExternal(id, new ShapeSpec(boxes, modelX, modelY, passable));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(YAW);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(YAW, viewYaw(context));
    }

    /** Quantize the player's view to the existing eight 45-degree yaw states. */
    protected static int viewYaw(BlockPlaceContext context) {
        var player = context.getPlayer();
        float rotation = player == null ? context.getHorizontalDirection().toYRot() : player.getYRot();
        return Mth.floor((Mth.wrapDegrees(rotation) + 22.5F) / 45.0F) & 7;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shape().forState(state);
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        ShapeSpec spec = shape();
        return passThrough || spec.passable ? Shapes.empty() : spec.forState(state);
    }

    private ShapeSpec shape() {
        ShapeSpec result = shape;
        if (result == null) {
            synchronized (this) {
                result = shape;
                if (result == null) {
                    result = ShapeCatalog.find(shapeId);
                    if (result == null) throw new IllegalStateException("No generated shape for " + shapeId);
                    shape = result;
                }
            }
        }
        return result;
    }

    static final class ShapeSpec {
        private final double[][] boxes;
        private final int modelX;
        private final int modelY;
        private final boolean passable;
        // Rotation key -> baked VoxelShape. Never recompute boxes during a shape query.
        private final Map<Integer, VoxelShape> rotated = new ConcurrentHashMap<>();

        ShapeSpec(double[][] boxes, int modelX, int modelY, boolean passable) {
            this.boxes = boxes;
            this.modelX = modelX;
            this.modelY = modelY;
            this.passable = passable;
        }

        private VoxelShape forState(BlockState state) {
            int yaw = state.getValue(YAW);
            int position = 0;
            int xRotation = modelX;
            if (state.hasProperty(AttachmentModelShapeBlock.ATTACHMENT)) {
                position = state.getValue(AttachmentModelShapeBlock.ATTACHMENT).ordinal();
                xRotation = position == 1 ? 90 : position == 2 ? 180 : modelX;
            } else if (state.hasProperty(SmallModelShapeBlock.FACE)) {
                position = state.getValue(SmallModelShapeBlock.FACE).ordinal();
                xRotation = position == 1 ? 90 : position == 2 ? 180 : modelX;
            }
            int key = yaw * 3 + position;
            final int resolvedX = xRotation;
            return rotated.computeIfAbsent(key, ignored -> bake(yaw, resolvedX));
        }

        private VoxelShape bake(int yaw, int xRotation) {
            Quaternionf model = new Quaternionf().rotationY((float) Math.toRadians(-modelY))
                    .mul(new Quaternionf().rotationX((float) Math.toRadians(xRotation)));
            Quaternionf rotation = new Quaternionf().rotationY((float) Math.toRadians(-yaw * 45))
                    .mul(model);
            VoxelShape result = Shapes.empty();
            for (double[] raw : boxes) {
                double[] low = {Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY};
                double[] high = {Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY};
                for (double x : new double[] {raw[0], raw[3]}) for (double y : new double[] {raw[1], raw[4]})
                        for (double z : new double[] {raw[2], raw[5]}) {
                    Vector3f point = new Vector3f((float) (x - 8), (float) (y - 8), (float) (z - 8));
                    rotation.transform(point).add(8, 8, 8);
                    low[0] = Math.min(low[0], point.x); low[1] = Math.min(low[1], point.y); low[2] = Math.min(low[2], point.z);
                    high[0] = Math.max(high[0], point.x); high[1] = Math.max(high[1], point.y); high[2] = Math.max(high[2], point.z);
                }
                result = Shapes.or(result, Block.box(low[0], low[1], low[2], high[0], high[1], high[2]));
            }
            return result;
        }
    }
}
