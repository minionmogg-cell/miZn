package com.personal.mizunocraft;
final class ShapeBucket107 {
    private ShapeBucket107() {}
    static ModelShapeBlock.ShapeSpec find(String id) {
        return switch (id) {
            case "barrel_0b" -> new ModelShapeBlock.ShapeSpec(new double[][]{{2.0,1.0,2.0,14.0,15.0,14.0},{0.0,0.0,0.0,16.0,16.0,2.0},{0.0,0.0,14.0,16.0,16.0,16.0},{0.0,0.0,2.0,2.0,16.0,14.0},{14.0,0.0,2.0,16.0,16.0,14.0},{7.0,15.0,4.0,12.0,16.0,7.0},{8.0,15.0,3.0,11.0,16.0,8.0}}, 0, 0, false);
            case "sugar_4" -> new ModelShapeBlock.ShapeSpec(new double[][]{{0.5,0.0,6.0,7.5,8.0,13.0},{8.5,0.0,3.0,15.5,8.0,10.0}}, 0, 0, false);
            default -> null;
        };
    }
}
