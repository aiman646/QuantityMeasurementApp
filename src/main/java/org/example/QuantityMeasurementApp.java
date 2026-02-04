package org.example;

public class QuantityMeasurementApp {

    public static void demonstrateFeetEquality() {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);

        System.out.println("Feet Equality: " + feet1.equals(feet2));
    }

    public static void demonstrateInchesEquality() {
        Inches inch1 = new Inches(10.0);
        Inches inch2 = new Inches(10.0);

        System.out.println("Inches Equality: " + inch1.equals(inch2));
    }

    public static void main(String[] args) {
        demonstrateFeetEquality();
        demonstrateInchesEquality();
    }
}
