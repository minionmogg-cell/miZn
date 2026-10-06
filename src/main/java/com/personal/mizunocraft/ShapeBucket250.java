package com.personal.mizunocraft;
final class ShapeBucket250 {
    private ShapeBucket250() {}
    static ModelShapeBlock.ShapeSpec find(String id) {
        return switch (id) {
            case "garden_breeze_columpio_arbol_spruce" -> new ModelShapeBlock.ShapeSpec(new double[][]{{7.6,-8.0,13.6,8.4,-6.25,14.4},{7.6,-8.0,1.6,8.4,-6.25,2.4},{7.6,28.0,13.6,8.4,30.75,14.4},{7.6,28.0,1.6,8.4,30.75,2.4},{7.75,14.0,13.75,8.25,22.0,14.25},{7.75,22.0,13.75,8.25,30.0,14.25},{7.75,22.0,1.75,8.25,30.0,2.25},{7.75,14.0,1.75,8.25,22.0,2.25},{7.75,6.0,13.75,8.25,14.0,14.25},{7.75,6.0,1.75,8.25,14.0,2.25},{7.75,-2.0,13.75,8.25,6.0,14.25},{7.75,-2.0,1.75,8.25,6.0,2.25}}, 0, 0, false);
            case "hananacraft_mossy_cobblestone_4_stonepath" -> new ModelShapeBlock.ShapeSpec(new double[][]{{2.0,-1.0,1.0,8.0,1.0,5.0},{8.0,-1.0,12.0,14.0,1.0,15.0},{10.0,-1.0,2.0,15.0,1.0,5.0},{12.0,-1.0,8.0,15.0,1.0,11.0},{1.0,-1.0,9.0,5.0,1.0,14.0},{6.0,-1.0,6.0,10.0,1.0,10.0}}, 0, 0, false);
            case "sugar_1b" -> new ModelShapeBlock.ShapeSpec(new double[][]{{9.0,0.0,6.0,14.0,7.0,11.0},{2.0,0.0,5.0,7.0,7.0,10.0}}, 0, 0, false);
            default -> null;
        };
    }
}
