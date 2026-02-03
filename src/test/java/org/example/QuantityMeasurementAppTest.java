package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    @Test
    public void testFeetEquality_SameValue(){
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);

        assertTrue(feet1.equals(feet2), "1.0 ft should be equal to 1.0 ft");


    }

    @Test
    public void testFeetEquality_DifferentValue(){
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(2.0);

        assertFalse(feet1.equals(feet2), "1.0 ft should not be equals to 2.0 ft");

    }

    @Test
    public void testFeetEquality_NullComparision(){
        Feet feet = new Feet(1.0);

        assertFalse(feet.equals(null),"feet should not be equals to null");

    }

    @Test
    public void testFeetEquality_NonNumericInput(){
        Feet feet = new Feet(1.0);
        String nonNumeric = "1.0";

        assertFalse(feet.equals(nonNumeric), "Feet value should not be non numeric value");

    }

    @Test
    public void testFeetEquality_SameReference(){
        Feet feet = new Feet(1.0);
        assertTrue(feet.equals(feet),"Object should be equals to itself");
    }
}
