package com.personal.mizunocraft;
final class ShapeBucket196 {
    private ShapeBucket196() {}
    static ModelShapeBlock.ShapeSpec find(String id) {
        return switch (id) {
            case "milk_bucket_5" -> new ModelShapeBlock.ShapeSpec(new double[][]{{5.0,0.0,7.0,11.0,2.0,13.0},{7.5,6.0,3.5,8.5,12.0,4.5},{6.5,0.01,2.5,9.5,7.01,5.5},{7.5,11.0,4.5,8.5,12.0,8.5},{3.0,0.0,4.0,13.0,1.0,12.0},{5.5,13.0,7.5,10.5,15.0,12.5},{5.5,15.0,7.5,10.5,18.0,12.5},{5.0,4.0,7.0,11.0,7.0,13.0},{4.0,3.0,6.0,12.0,11.0,14.0},{6.5,11.0,8.5,9.5,13.0,11.5},{4.5,14.0,6.5,11.5,23.0,13.5}}, 0, 0, false);
            default -> null;
        };
    }
}
