package org.example.geometry.utils;

public class UnitConverter {
    public static double metersToCentimeters(double meters) {
        return meters * 100;
    }

    public static double centimetersToMeters(double centimeters) {
        return centimeters / 100;
    }

    public static double squareMetersToSquareCentimeters(double squareMeters) {
        return squareMeters * 10000;
    }

    public static double squareCentimetersToSquareMeters(double squareCentimeters) {
        return squareCentimeters / 10000;
    }
}
