package com.personal.mizunocraft;
final class ShapeBucket109 {
    private ShapeBucket109() {}
    static ModelShapeBlock.ShapeSpec find(String id) {
        return switch (id) {
            case "chest_2a" -> new ModelShapeBlock.ShapeSpec(new double[][]{{2.0,0.0,2.0,14.0,11.0,14.0}}, 0, 0, false);
            case "painting_decor_33b" -> new ModelShapeBlock.ShapeSpec(new double[][]{{0.0,3.0,0.0,16.0,5.0,10.0},{2.0,0.0,0.0,4.0,3.0,4.0},{12.0,0.0,0.0,14.0,3.0,4.0},{2.0,5.0,1.0,5.0,14.0,7.0},{5.0,5.0,1.0,8.0,15.0,8.0},{8.0,5.0,1.0,11.0,14.0,7.0},{11.0,5.0,1.0,14.0,15.0,8.0}}, 0, 0, true);
            case "sugar_6" -> new ModelShapeBlock.ShapeSpec(new double[][]{{4.5,0.0,4.5,11.5,9.0,11.5},{4.5,9.0,4.5,11.5,11.0,11.5},{5.5,11.0,5.5,10.5,12.0,10.5},{7.25,11.5,7.25,8.75,12.5,8.75}}, 0, 0, false);
            case "sweet_berries_1_top" -> new ModelShapeBlock.ShapeSpec(new double[][]{{1.5,4.0,7.9375,14.5,28.0,8.0625},{7.9375,4.0,1.5,8.0625,28.0,14.5},{2.0,0.0,2.0,14.0,3.0,14.0},{3.0,1.0,1.0,13.0,4.0,3.0},{3.0,1.0,13.0,13.0,4.0,15.0},{1.0,1.0,1.0,3.0,4.0,15.0},{13.0,1.0,1.0,15.0,4.0,15.0},{10.1522,4.2346,10.0,13.8478,5.7654,13.0},{3.0,4.0,2.1522,6.0,6.0,9.0},{5.0,3.0,8.0,9.0,6.0,13.0},{8.0,1.0,4.0,12.0,6.0,10.0},{6.0,4.0,4.0,9.0,7.0,7.0}}, 0, 0, false);
            default -> null;
        };
    }
}
