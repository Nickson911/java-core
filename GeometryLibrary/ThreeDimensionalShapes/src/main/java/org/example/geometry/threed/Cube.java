package org.example.geometry.threed;

public class Cube implements ThreeDShape {
    private final double side;

    public Cube(double side) {
        this.side = side;
    }

    @Override
    public double volume() {
        return Math.pow(side, 3);
    }

    @Override
    public double surfaceArea() {
        return 6 * Math.pow(side, 2);
    }

    public double getSide() {
        return side;
    }
}
