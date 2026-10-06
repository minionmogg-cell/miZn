package com.personal.mizunocraft;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.server.level.ServerLevel;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/** Selection and collision shapes generated from the block model elements. */
public final class ModelShapeBlock extends Block {
    public static final IntegerProperty ORIENTATION = IntegerProperty.create("orientation", 0, 23);
    public static final BooleanProperty DIAGONAL = BooleanProperty.create("diagonal");
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    private final String shapeId;
    private volatile ShapeSpec shape;

    public ModelShapeBlock(String id, BlockBehaviour.Properties properties) {
        super(properties.noOcclusion().sound(SoundType.WOOD));
        this.shapeId = id;
        registerDefaultState(stateDefinition.any().setValue(ORIENTATION, 0).setValue(DIAGONAL, false).setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(ORIENTATION, DIAGONAL, FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return state.getValue(ORIENTATION) == 0 && !state.getValue(DIAGONAL) ? RenderShape.MODEL : RenderShape.INVISIBLE;
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState next, boolean moving) {
        if (!state.is(next.getBlock()) && level instanceof ServerLevel server) {
            RotationKeyItem.removeDisplay(server, pos);
        }
        super.onRemove(state, level, pos, next, moving);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shape().forState(state);
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        ShapeSpec spec = shape();
        return spec.passable ? Shapes.empty() : spec.forState(state);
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
            int orientation = state.getValue(ORIENTATION);
            boolean diagonal = state.getValue(DIAGONAL);
            int facing = state.getValue(FACING).get2DDataValue();
            int key = (orientation * 2 + (diagonal ? 1 : 0)) * 4 + facing;
            return rotated.computeIfAbsent(key, ignored -> bake(orientation, diagonal, state.getValue(FACING)));
        }

        private VoxelShape bake(int orientation, boolean diagonal, Direction facing) {
            int yaw = switch (facing) {
                case EAST -> 90;
                case SOUTH -> 180;
                case WEST -> 270;
                default -> 0;
            };
            Quaternionf base = new Quaternionf().rotationY((float) Math.toRadians(-modelY - yaw))
                    .mul(new Quaternionf().rotationX((float) Math.toRadians(modelX)));
            Quaternionf rotation = DecorRotation.quaternion(orientation, diagonal).mul(base);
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
