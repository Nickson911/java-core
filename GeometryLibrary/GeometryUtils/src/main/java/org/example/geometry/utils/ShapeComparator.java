package org.example.geometry.utils;

import org.example.geometry.Shape;

public class ShapeComparator {
    public static Shape compareByArea(Shape shape1, Shape shape2) {
        return shape1.area() > shape2.area() ? shape1 : shape2;
    }

    public static Shape compareByPerimeter(Shape shape1, Shape shape2) {
        return shape1.perimeter() > shape2.perimeter() ? shape1 : shape2;
    }

    public static String getLargerShapeInfo(Shape shape1, Shape shape2) {
        Shape largerByArea = compareByArea(shape1, shape2);
        Shape largerByPerimeter = compareByPerimeter(shape1, shape2);
        
        return String.format("Larger by area: %s (area=%.2f), Larger by perimeter: %s (perimeter=%.2f)",
                largerByArea.getClass().getSimpleName(), largerByArea.area(),
                largerByPerimeter.getClass().getSimpleName(), largerByPerimeter.perimeter());
    }
}
