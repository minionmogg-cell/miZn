package com.personal.mizunocraft;

import com.google.gson.Gson;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Shared server/client shape data. Each model and its 24 states are loaded/baked on demand. */
final class AttachmentShapes {
    private static final Map<String, AttachmentShapes> MODELS = new ConcurrentHashMap<>();
    private final Data data;
    private final Map<Integer, VoxelShape> cache = new ConcurrentHashMap<>();
    private static final class State { double[][] matrix; double[] bounds; }
    private static final class Data { boolean passable; double[][][] elements; State[] states; }

    private AttachmentShapes(String id) {
        String path = "/assets/mizunocraft/attachment_shapes/" + id + ".json";
        try (InputStream stream = AttachmentShapes.class.getResourceAsStream(path)) {
            if (stream == null) throw new IllegalStateException("Missing attachment geometry: " + id);
            data = new Gson().fromJson(new InputStreamReader(stream, StandardCharsets.UTF_8), Data.class);
            if (data.states.length != 24 || data.elements.length == 0)
                throw new IllegalStateException("Invalid attachment geometry: " + id);
        } catch (java.io.IOException e) { throw new IllegalStateException("Cannot read " + path, e); }
    }

    static AttachmentShapes find(String id) { return MODELS.computeIfAbsent(id, AttachmentShapes::new); }
    boolean passable() { return data.passable; }
    VoxelShape forState(int yaw, int position) {
        if (yaw < 0 || yaw > 7 || position < 0 || position > 2) throw new IllegalArgumentException("Attachment state");
        return cache.computeIfAbsent(position * 8 + yaw, this::bake);
    }

    private VoxelShape bake(int key) {
        State state = data.states[key];
        VoxelShape result = Shapes.empty();
        for (double[][] vertices : data.elements) {
            double[] low = {Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY};
            double[] high = {Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY};
            for (double[] vertex : vertices) {
                for (int i = 0; i < 3; i++) {
                    double[] m = state.matrix[i];
                    double v = m[0]*vertex[0] + m[1]*vertex[1] + m[2]*vertex[2] + m[3]*16;
                    low[i] = Math.min(low[i], v); high[i] = Math.max(high[i], v);
                }
            }
            // A zero-thickness textured face still needs a selectable surface.
            for (int i = 0; i < 3; i++) if (high[i]-low[i] < .125) {
                double middle = (low[i]+high[i])/2;
                low[i] = middle-.0625; high[i] = middle+.0625;
            }
            result = Shapes.or(result, Shapes.box(low[0]/16, low[1]/16, low[2]/16, high[0]/16, high[1]/16, high[2]/16));
        }
        var actual = result.bounds();
        double[] b = {actual.minX*16, actual.minY*16, actual.minZ*16, actual.maxX*16, actual.maxY*16, actual.maxZ*16};
        for (int i = 0; i < 6; i++) if (Math.abs(b[i]-state.bounds[i]) > .063)
            throw new IllegalStateException("Attachment model/shape bounds differ at state " + key);
        return result;
    }
}
