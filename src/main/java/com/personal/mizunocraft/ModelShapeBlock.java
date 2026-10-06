package com.personal.mizunocraft;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Selection and collision shapes generated from the block model elements. */
public final class ModelShapeBlock extends Block {
    private static final Map<String, ShapeSpec> SHAPES = loadShapes();
    private final ShapeSpec shape;

    public ModelShapeBlock(String id, BlockBehaviour.Properties properties) {
        super(properties.noOcclusion().sound(SoundType.WOOD));
        this.shape = SHAPES.get(id);
        if (this.shape == null) {
            throw new IllegalStateException("No generated shape for " + id);
        }
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shape.forState(state);
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shape.passable ? Shapes.empty() : shape.forState(state);
    }

    private static Map<String, ShapeSpec> loadShapes() {
        Map<String, ShapeSpec> result = new HashMap<>();
        try (InputStream stream = ModelShapeBlock.class.getClassLoader().getResourceAsStream("assets/mizunocraft/shapes.json")) {
            if (stream == null) throw new IllegalStateException("Missing generated shapes.json");
            JsonObject root = JsonParser.parseReader(new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject();
            for (Map.Entry<String, JsonElement> entry : root.entrySet()) {
                JsonObject data = entry.getValue().getAsJsonObject();
                JsonArray allBoxes = data.getAsJsonArray("boxes");
                double[][] boxes = new double[allBoxes.size()][6];
                for (int i = 0; i < allBoxes.size(); i++) {
                    JsonArray box = allBoxes.get(i).getAsJsonArray();
                    for (int j = 0; j < 6; j++) boxes[i][j] = box.get(j).getAsDouble();
                }
                result.put(entry.getKey(), new ShapeSpec(boxes, data.get("x").getAsInt(), data.get("y").getAsInt(), data.get("passable").getAsBoolean()));
            }
        } catch (Exception e) {
            throw new IllegalStateException("Failed to read generated block shapes", e);
        }
        return Map.copyOf(result);
    }

    private static final class ShapeSpec {
        private final double[][] boxes;
        private final int modelX;
        private final int modelY;
        private final boolean passable;
        // Rotation key -> baked VoxelShape. Never recompute boxes during a shape query.
        private final Map<Integer, VoxelShape> rotated = new ConcurrentHashMap<>();

        private ShapeSpec(double[][] boxes, int modelX, int modelY, boolean passable) {
            this.boxes = boxes;
            this.modelX = modelX;
            this.modelY = modelY;
            this.passable = passable;
        }

        private VoxelShape forState(BlockState state) {
            int x = modelX;
            int y = modelY;
            Direction facing = null;
            if (state.hasProperty(BlockStateProperties.FACING)) {
                facing = state.getValue(BlockStateProperties.FACING);
            } else if (state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
                facing = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
            }
            if (facing != null) {
                switch (facing) {
                    case EAST -> y += 90;
                    case SOUTH -> y += 180;
                    case WEST -> y += 270;
                    case UP -> x += 270;
                    case DOWN -> x += 90;
                    default -> { }
                }
            }
            int xTurns = Math.floorMod(x / 90, 4);
            int yTurns = Math.floorMod(y / 90, 4);
            int key = (xTurns << 2) | yTurns;
            return rotated.computeIfAbsent(key, ignored -> bake(xTurns, yTurns));
        }

        private VoxelShape bake(int xTurns, int yTurns) {
            VoxelShape result = Shapes.empty();
            for (double[] raw : boxes) {
                double[] box = raw.clone();
                for (int i = 0; i < xTurns; i++) {
                    box = new double[] {box[0], 16 - box[5], box[1], box[3], 16 - box[2], box[4]};
                }
                for (int i = 0; i < yTurns; i++) {
                    box = new double[] {16 - box[5], box[1], box[0], 16 - box[2], box[4], box[3]};
                }
                result = Shapes.or(result, Block.box(box[0], box[1], box[2], box[3], box[4], box[5]));
            }
            return result;
        }
    }
}
