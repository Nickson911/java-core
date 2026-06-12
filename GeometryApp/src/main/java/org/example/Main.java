package org.example;

import org.example.geometry.Circle;
import org.example.geometry.Rectangle;
import org.example.geometry.Shape;
import org.example.geometry.Triangle;
import org.example.geometry.threed.Cube;
import org.example.geometry.threed.Sphere;
import org.example.geometry.threed.ThreeDShape;
import org.example.geometry.utils.ShapeComparator;
import org.example.geometry.utils.UnitConverter;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 2D Shapes ===");
        
        Shape circle = new Circle(5);
        System.out.println("Circle (radius=5):");
        System.out.println("  Area: " + circle.area());
        System.out.println("  Perimeter: " + circle.perimeter());
        
        Shape rectangle = new Rectangle(4, 6);
        System.out.println("\nRectangle (width=4, height=6):");
        System.out.println("  Area: " + rectangle.area());
        System.out.println("  Perimeter: " + rectangle.perimeter());
        
        Shape triangle = new Triangle(3, 4, 5);
        System.out.println("\nTriangle (sides=3, 4, 5):");
        System.out.println("  Area: " + triangle.area());
        System.out.println("  Perimeter: " + triangle.perimeter());
        
        System.out.println("\n=== Shape Comparison ===");
        System.out.println(ShapeComparator.getLargerShapeInfo(circle, rectangle));
        
        System.out.println("\n=== Unit Conversion ===");
        double areaInSquareMeters = circle.area();
        double areaInSquareCentimeters = UnitConverter.squareMetersToSquareCentimeters(areaInSquareMeters);
        System.out.println("Circle area: " + areaInSquareMeters + " m² = " + areaInSquareCentimeters + " cm²");
        
        System.out.println("\n=== 3D Shapes ===");
        
        ThreeDShape cube = new Cube(3);
        System.out.println("Cube (side=3):");
        System.out.println("  Volume: " + cube.volume());
        System.out.println("  Surface Area: " + cube.surfaceArea());
        
        ThreeDShape sphere = new Sphere(4);
        System.out.println("\nSphere (radius=4):");
        System.out.println("  Volume: " + sphere.volume());
        System.out.println("  Surface Area: " + sphere.surfaceArea());
    }
}
