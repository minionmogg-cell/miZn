package com.personal.mizunocraft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/** The 24 rotations of a cube, numbered with the identity first. */
public final class DecorRotation {
    private static final List<Quaternionf> ROTATIONS = new ArrayList<>();
    private static final Map<String, Integer> INDEX = new HashMap<>();
    private static final Quaternionf DIAGONAL = new Quaternionf().rotationY((float) Math.toRadians(45));

    static {
        add(new Quaternionf());
        for (int i = 0; i < ROTATIONS.size(); i++) {
            Quaternionf current = ROTATIONS.get(i);
            add(new Quaternionf().rotationX((float) Math.PI / 2).mul(current));
            add(new Quaternionf().rotationY((float) Math.PI / 2).mul(current));
            add(new Quaternionf().rotationZ((float) Math.PI / 2).mul(current));
        }
        if (ROTATIONS.size() != 24) throw new IllegalStateException("Expected 24 cube rotations");
    }

    private DecorRotation() { }

    private static void add(Quaternionf rotation) {
        String key = key(rotation);
        if (!INDEX.containsKey(key)) {
            INDEX.put(key, ROTATIONS.size());
            ROTATIONS.add(rotation.normalize());
        }
    }

    private static String key(Quaternionf rotation) {
        StringBuilder result = new StringBuilder();
        for (Vector3f axis : new Vector3f[] {new Vector3f(1, 0, 0), new Vector3f(0, 1, 0), new Vector3f(0, 0, 1)}) {
            rotation.transform(axis);
            result.append(Math.round(axis.x)).append(',').append(Math.round(axis.y)).append(',').append(Math.round(axis.z)).append(';');
        }
        return result.toString();
    }

    public static int turn(int orientation, char axis) {
        Quaternionf quarter = switch (axis) {
            case 'x' -> new Quaternionf().rotationX((float) Math.PI / 2);
            case 'z' -> new Quaternionf().rotationZ((float) Math.PI / 2);
            default -> new Quaternionf().rotationY((float) Math.PI / 2);
        };
        Integer next = INDEX.get(key(quarter.mul(ROTATIONS.get(orientation))));
        if (next == null) throw new IllegalStateException("Missing rotated orientation");
        return next;
    }

    public static Quaternionf quaternion(int orientation, boolean diagonal) {
        Quaternionf result = new Quaternionf(ROTATIONS.get(orientation));
        return diagonal ? new Quaternionf(DIAGONAL).mul(result) : result;
    }
}
