package com.personal.mizunocraft;
final class ShapeBucket187 {
    private ShapeBucket187() {}
    static ModelShapeBlock.ShapeSpec find(String id) {
        return switch (id) {
            case "book_and_quill_3" -> new ModelShapeBlock.ShapeSpec(new double[][]{{1.5,0.0,8.0,14.5,2.0,15.0},{1.5,2.0,8.0,14.5,3.0,12.0},{1.5,0.0,3.0,14.5,6.0,8.0},{1.5,0.0,1.0,14.5,7.0,3.0},{1.0,5.0,3.0,16.0,7.0,5.0},{5.0,6.9893,3.4589,12.0,10.6887,4.9988},{2.5,2.4275,9.0154,13.5,4.341,13.6348}}, 0, 0, false);
            case "cartography_table_1" -> new ModelShapeBlock.ShapeSpec(new double[][]{{5.0,0.0,5.0,11.0,1.0,11.0},{6.0,1.0,6.0,10.0,3.0,10.0},{7.5,3.0,7.5,8.5,16.0,8.5},{7.0,4.0,7.0,9.0,5.0,9.0},{7.0,14.0,7.0,9.0,15.0,9.0},{8.5,3.0,7.9425,14.5,16.0,8.0675},{3.5,5.0,3.5,12.5,14.0,12.5}}, 0, 0, false);
            case "hananacraft_darkoak_planks_stool2" -> new ModelShapeBlock.ShapeSpec(new double[][]{{2.0,5.0,2.0,14.0,6.0,14.0},{2.0,0.0,2.0,4.0,5.0,4.0},{12.0,0.0,2.0,14.0,5.0,4.0},{12.0,0.0,12.0,14.0,5.0,14.0},{2.0,0.0,12.0,4.0,5.0,14.0},{2.0,6.0,2.0,14.0,8.0,14.0}}, 0, 0, false);
            case "hananacraft_mossy_cobblestone_5_stonepath" -> new ModelShapeBlock.ShapeSpec(new double[][]{{1.0,-1.0,1.0,6.0,1.0,5.0},{4.0,-1.0,7.0,15.0,1.0,15.0}}, 0, 0, false);
            case "torch_1_wall" -> new ModelShapeBlock.ShapeSpec(new double[][]{{4.5,3.0,2.0,11.5,18.0,6.0},{4.0,9.0,1.5,12.0,12.0,6.5}}, 0, 0, false);
            default -> null;
        };
    }
}
