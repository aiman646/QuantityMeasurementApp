package org.example;

public class QuantityMeasurementApp {
    public static void main(String[] args) {

        Feet feet1 = new Feet(1.0);
        Inches inches12 = new Inches(12.0);

        System.out.println("1 feet == 12 inches ? " + feet1.equals(inches12)); // true

        Yards yard1 = new Yards(1.0);
        Feet feet3 = new Feet(3.0);

        System.out.println("1 yard == 3 feet ? " + yard1.equals(feet3)); // true

        Centimeters cm254 = new Centimeters(2.54);
        Inches inch1 = new Inches(1.0);

        System.out.println("2.54 cm == 1 inch ? " + cm254.equals(inch1)); // true

        Centimeters cm9144 = new Centimeters(91.44);
        System.out.println("91.44 cm == 1 yard ? " + cm9144.equals(yard1)); // true
    }
}