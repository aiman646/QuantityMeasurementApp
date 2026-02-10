package org.example;

public class QuantityMeasurementApp {
    public static void main(String[] args) {
        System.out.println("3 feet -> inches = " + Length.convert(3.0, LengthUnit.FEET, LengthUnit.INCHES));
        Length yards = new Length(2.0, LengthUnit.YARDS);
        System.out.println("2 yards -> inches (instance) = " + yards.convertTo(LengthUnit.INCHES).getValue());
    }
}