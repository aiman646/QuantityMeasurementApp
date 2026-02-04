package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    // ---------- FEET TESTS (UC1) ----------

    @Test
    public void testFeetEquality_SameValue() {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);

        assertTrue(feet1.equals(feet2));
    }

    @Test
    public void testFeetEquality_DifferentValue() {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(2.0);

        assertFalse(feet1.equals(feet2));
    }

    @Test
    public void testFeetEquality_NullComparison() {
        Feet feet = new Feet(1.0);
        assertFalse(feet.equals(null));
    }

    @Test
    public void testFeetEquality_WrongType() {
        Feet feet = new Feet(1.0);
        assertFalse(feet.equals("1.0"));
    }

    @Test
    public void testFeetEquality_SameReference() {
        Feet feet = new Feet(1.0);
        assertTrue(feet.equals(feet));
    }

    // ---------- INCHES TESTS (UC2) ----------

    @Test
    public void testInchesEquality_SameValue() {
        Inches inch1 = new Inches(10.0);
        Inches inch2 = new Inches(10.0);

        assertTrue(inch1.equals(inch2));
    }

    @Test
    public void testInchesEquality_DifferentValue() {
        Inches inch1 = new Inches(10.0);
        Inches inch2 = new Inches(12.0);

        assertFalse(inch1.equals(inch2));
    }

    @Test
    public void testInchesEquality_NullComparison() {
        Inches inch = new Inches(10.0);
        assertFalse(inch.equals(null));
    }

    @Test
    public void testInchesEquality_WrongType() {
        Inches inch = new Inches(10.0);
        assertFalse(inch.equals(new Feet(10.0)));
    }

    @Test
    public void testInchesEquality_SameReference() {
        Inches inch = new Inches(10.0);
        assertTrue(inch.equals(inch));
    }
}
