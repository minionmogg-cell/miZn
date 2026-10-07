package com.personal.mizunocraft;

import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Executes the actual Minecraft VoxelShape implementation, not only Python bounds math. */
class AttachmentShapesTest {
    @Test void collisionAndSelectionFollowTheBlockStateOnBothPrototypes() {
        net.minecraft.SharedConstants.tryDetectVersion();
        net.minecraft.server.Bootstrap.bootStrap();
        for (String id : new String[] {"vine_0", "hananacraft_cabinet3"}) {
            var block = (AttachmentGeometryBlock) net.minecraft.core.registries.BuiltInRegistries.BLOCK.get(
                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MizunoCraft.MODID, id));
            assertEquals(24, block.getStateDefinition().getPossibleStates().size());
            for (var state : block.getStateDefinition().getPossibleStates()) {
                var selection = block.getShape(state, null, net.minecraft.core.BlockPos.ZERO,
                        net.minecraft.world.phys.shapes.CollisionContext.empty());
                var collision = block.getCollisionShape(state, null, net.minecraft.core.BlockPos.ZERO,
                        net.minecraft.world.phys.shapes.CollisionContext.empty());
                if (id.equals("vine_0")) assertTrue(collision.isEmpty());
                else assertSame(selection, collision);
                assertFalse(selection.isEmpty());
            }
        }
    }

    @Test void everyModelAndStateMatchesRenderedVertexBoundsAndIsCached() throws Exception {
        try (var stream = getClass().getResourceAsStream("/assets/mizunocraft/attachment_ids.json")) {
            assertNotNull(stream);
            var ids = JsonParser.parseReader(new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject();
            int checked = 0;
            for (var entry : ids.entrySet()) {
                String id = entry.getKey();
                var spec = AttachmentShapes.find(id);
                assertEquals(entry.getValue().getAsString().equals("plant"), spec.passable(), id);
                try (var geometry = getClass().getResourceAsStream("/assets/mizunocraft/attachment_shapes/" + id + ".json")) {
                    var states = JsonParser.parseReader(new InputStreamReader(geometry, StandardCharsets.UTF_8))
                            .getAsJsonObject().getAsJsonArray("states");
                    for (int position = 0; position < 3; position++) for (int yaw = 0; yaw < 8; yaw++) {
                        var shape = spec.forState(yaw, position);
                        assertFalse(shape.isEmpty(), id);
                        assertSame(shape, spec.forState(yaw, position), id + ": cache");
                        var box = shape.bounds();
                        double[] actual = {box.minX,box.minY,box.minZ,box.maxX,box.maxY,box.maxZ};
                        var expected = states.get(position*8+yaw).getAsJsonObject().getAsJsonArray("bounds");
                        for (int axis = 0; axis < 6; axis++) assertEquals(expected.get(axis).getAsDouble(), actual[axis]*16, .063, id+":"+position+":"+yaw);
                        checked++;
                    }
                }
            }
            System.out.println("Actual VoxelShapes verified: " + ids.size() + " models, " + checked + " states");
        }
    }
}
