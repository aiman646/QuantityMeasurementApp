package org.example;

public class QuantityMeasurementApp {

    public static void main(String[] args) {

        Length oneFoot = new Length(1.0, LengthUnit.FEET);
        Length twelveInches = new Length(12.0, LengthUnit.INCHES);

        System.out.println("1 ft == 12 inches : " + oneFoot.equals(twelveInches));
    }
}
