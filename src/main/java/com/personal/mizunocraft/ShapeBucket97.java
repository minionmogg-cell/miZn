package com.personal.mizunocraft;
final class ShapeBucket97 {
    private ShapeBucket97() {}
    static ModelShapeBlock.ShapeSpec find(String id) {
        return switch (id) {
            case "book_7" -> new ModelShapeBlock.ShapeSpec(new double[][]{{7.0,0.25,1.5,10.0,2.75,14.5},{9.9325,2.75,1.5,10.0575,3.25,14.5},{8.0,3.1825,1.5,10.0,3.3075,14.5},{6.75,0.0,7.5,10.25,3.5,8.5},{6.5978,3.4525,5.5766,9.9763,3.5775,10.0375}}, 0, 0, false);
            case "glass_bottle_7" -> new ModelShapeBlock.ShapeSpec(new double[][]{{2.0,0.0,4.0,14.0,1.0,12.0},{2.0,0.0,3.0,14.0,7.0,4.0},{2.0,0.0,12.0,14.0,7.0,13.0},{1.0,0.0,3.0,2.0,7.0,13.0},{14.0,0.0,3.0,15.0,7.0,13.0},{2.75,1.0,5.5,7.75,10.0,10.5},{4.25,10.0,7.0,6.25,14.0,9.0},{3.75,12.0,6.5,6.75,13.0,9.5},{8.75,1.0,5.5,13.75,10.0,10.5},{10.25,10.0,7.0,12.25,14.0,9.0},{9.75,12.0,6.5,12.75,13.0,9.5}}, 0, 0, false);
            case "hananacraft_pink_carpet_1_stairs" -> new ModelShapeBlock.ShapeSpec(new double[][]{{0.0,8.0,8.0,16.0,9.0,16.0},{0.0,16.0,0.0,16.0,17.0,8.0},{0.0,9.0,8.0,16.0,17.0,9.0},{0.0,0.0,16.0,16.0,9.0,17.0}}, 0, 0, true);
            case "painting_decor_6" -> new ModelShapeBlock.ShapeSpec(new double[][]{{6.5,13.0,0.0,9.5,16.0,1.0},{3.5,0.0,0.0,12.5,13.0,1.0}}, 0, 0, true);
            default -> null;
        };
    }
}
