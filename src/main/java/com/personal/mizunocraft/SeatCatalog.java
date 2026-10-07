package com.personal.mizunocraft;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/** Immutable geometry-derived seat locations; initialized only on first seat interaction. */
final class SeatCatalog {
    private static final class Data {
        static final Map<String, Map<String, double[][]>> ALL = load();
        static Map<String, Map<String, double[][]>> load() {
            try (var stream = SeatCatalog.class.getResourceAsStream("/assets/mizunocraft/seats.json")) {
                if (stream == null) throw new IllegalStateException("Missing seating catalog");
                return new Gson().fromJson(new InputStreamReader(stream, StandardCharsets.UTF_8),
                        new TypeToken<Map<String, Map<String, double[][]>>>() {}.getType());
            } catch (java.io.IOException e) { throw new IllegalStateException("Cannot read seating catalog", e); }
        }
    }
    static String stateKey(BlockState state) {
        if (!state.hasProperty(ModelShapeBlock.YAW)) return "";
        String key = "yaw=" + state.getValue(ModelShapeBlock.YAW);
        if (state.hasProperty(AttachmentModelShapeBlock.ATTACHMENT))
            key += ",attachment=" + state.getValue(AttachmentModelShapeBlock.ATTACHMENT).getSerializedName();
        else if (state.hasProperty(SmallModelShapeBlock.FACE))
            key += ",face=" + state.getValue(SmallModelShapeBlock.FACE).getSerializedName();
        return key;
    }
    static Vec3[] points(BlockState state) {
        var key = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        if (!key.getNamespace().equals(MizunoCraft.MODID)) return new Vec3[0];
        var entries = Data.ALL.get(key.getPath());
        if (entries == null) return new Vec3[0];
        var points = entries.get(stateKey(state));
        if (points == null) return new Vec3[0];
        Vec3[] result = new Vec3[points.length];
        for (int i = 0; i < points.length; i++) result[i] = new Vec3(points[i][0], points[i][1], points[i][2]);
        return result;
    }
}
