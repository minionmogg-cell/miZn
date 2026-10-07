package com.personal.mizunocraft;
final class ShapeBucket129 {
    private ShapeBucket129() {}
    static ModelShapeBlock.ShapeSpec find(String id) {
        return switch (id) {
            case "ghoulcraft_furniture_acacia_fence_a11" -> new ModelShapeBlock.ShapeSpec(new double[][]{{1.0,0.0,2.0,4.0,2.0,14.0},{1.0,2.0,4.0,4.0,3.0,12.0},{1.5,3.0,6.0,3.5,11.0,10.0},{1.7,5.0,5.0,3.7,9.0,11.0},{1.0,11.0,3.5,4.0,15.5,12.5},{3.5,6.0,6.0,12.5,8.0,10.0},{12.0,11.0,3.5,15.0,15.5,12.5},{12.4,5.0,5.0,14.4,9.0,11.0},{12.5,3.0,6.0,14.5,11.0,10.0},{12.0,2.0,4.0,15.0,3.0,12.0},{12.0,0.0,2.0,15.0,2.0,14.0}}, 0, 0, false);
            default -> null;
        };
    }
}
