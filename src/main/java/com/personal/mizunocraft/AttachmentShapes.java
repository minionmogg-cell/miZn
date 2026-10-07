package com.personal.mizunocraft;

import com.google.gson.Gson;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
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
        List<double[]> boxes = new ArrayList<>();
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
            boxes.add(new double[] {low[0],low[1],low[2],high[0],high[1],high[2]});
        }
        // Bound the voxel grid while retaining EVERY element's envelope.
        // Unlike truncating the first 12 elements, merging cannot hide foliage
        // from the selection shape or move its outer bounds.
        if (boxes.size() > 24) {
            double[] extent = boxes.getFirst().clone();
            for (double[] box : boxes) extent = union(extent, box);
            int axis = extent[3]-extent[0] >= extent[4]-extent[1] ? 0 : 1;
            if (extent[5]-extent[2] > extent[axis+3]-extent[axis]) axis = 2;
            final int splitAxis = axis;
            boxes.sort(java.util.Comparator.comparingDouble(b -> b[splitAxis]+b[splitAxis+3]));
            int group = (boxes.size()+23)/24;
            List<double[]> compact = new ArrayList<>();
            for (int i = 0; i < boxes.size(); i += group) {
                double[] box = boxes.get(i);
                for (int j = i+1; j < Math.min(i+group, boxes.size()); j++) box=union(box, boxes.get(j));
                compact.add(box);
            }
            boxes = compact;
        }
        VoxelShape result = Shapes.empty();
        for (double[] b : boxes) result = Shapes.or(result,
                Shapes.box(b[0]/16,b[1]/16,b[2]/16,b[3]/16,b[4]/16,b[5]/16));
        var actual = result.bounds();
        double[] b = {actual.minX*16, actual.minY*16, actual.minZ*16, actual.maxX*16, actual.maxY*16, actual.maxZ*16};
        for (int i = 0; i < 6; i++) if (Math.abs(b[i]-state.bounds[i]) > .063)
            throw new IllegalStateException("Attachment model/shape bounds differ at state " + key);
        return result;
    }
    private static double[] union(double[] a, double[] b) {
        return new double[] {Math.min(a[0],b[0]),Math.min(a[1],b[1]),Math.min(a[2],b[2]),
                Math.max(a[3],b[3]),Math.max(a[4],b[4]),Math.max(a[5],b[5])};
    }
}
