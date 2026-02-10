package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * QuantityMeasurementAppTest
 */
public class QuantityMeasurementAppTest {

    // --------------------
    // UC1: Feet Class Tests
    // --------------------

    @Test
    public void testFeetEquality_SameValue() {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);
        assertTrue(feet1.equals(feet2), "1.0 ft should equal 1.0 ft");
    }

    @Test
    public void testFeetEquality_DifferentValue() {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(2.0);
        assertFalse(feet1.equals(feet2), "1.0 ft should NOT equal 2.0 ft");
    }

    @Test
    public void testFeetEquality_NullComparison() {
        Feet feet = new Feet(1.0);
        assertFalse(feet.equals(null));
    }

    @Test
    public void testFeetEquality_NonNumericInput() {
        Feet feet = new Feet(1.0);
        String nonNumeric = "1.0";
        assertFalse(feet.equals(nonNumeric));
    }

    @Test
    public void testFeetEquality_SameReference() {
        Feet feet = new Feet(1.0);
        assertTrue(feet.equals(feet));
    }

    // --------------------
    // UC2/UC3 Length Equality Tests
    // --------------------

    @Test
    void testFeetEquality_UsingLength() {
        Length l1 = new Length(1.0, LengthUnit.FEET);
        Length l2 = new Length(1.0, LengthUnit.FEET);
        assertEquals(l1, l2);
    }

    @Test
    void testInchesEquality_UsingLength() {
        Length l1 = new Length(10.0, LengthUnit.INCHES);
        Length l2 = new Length(10.0, LengthUnit.INCHES);
        assertEquals(l1, l2);
    }

    @Test
    void testFeetInchesComparison_UsingLength() {
        Length f = new Length(1.0, LengthUnit.FEET);
        Length i = new Length(12.0, LengthUnit.INCHES);
        assertEquals(f, i);
    }

    @Test
    void testDifferentValues_NotEqual_UsingLength() {
        Length f = new Length(1.0, LengthUnit.FEET);
        Length i = new Length(10.0, LengthUnit.INCHES);
        assertNotEquals(f, i);
    }

    // --------------------
    // UC4: Added Units – Yards and Centimeters
    // --------------------

    @Test
    void testYardEquality_SameValue() {
        assertEquals(new Length(1.0, LengthUnit.YARDS), new Length(1.0, LengthUnit.YARDS));
    }

    @Test
    void testYardEquality_DifferentValue() {
        assertNotEquals(new Length(1.0, LengthUnit.YARDS), new Length(2.0, LengthUnit.YARDS));
    }

    @Test
    void testYardToFeet_Equivalent() {
        assertEquals(new Length(1.0, LengthUnit.YARDS), new Length(3.0, LengthUnit.FEET));
    }

    @Test
    void testFeetToYard_Equivalent() {
        assertEquals(new Length(3.0, LengthUnit.FEET), new Length(1.0, LengthUnit.YARDS));
    }

    @Test
    void testYardToInches_Equivalent() {
        assertEquals(new Length(1.0, LengthUnit.YARDS), new Length(36.0, LengthUnit.INCHES));
    }

    @Test
    void testInchesToYard_Equivalent() {
        assertEquals(new Length(36.0, LengthUnit.INCHES), new Length(1.0, LengthUnit.YARDS));
    }

    @Test
    void testCentimeterToInches_Equivalent() {
        assertEquals(new Length(1.0, LengthUnit.CENTIMETERS),
                new Length(0.393701, LengthUnit.INCHES));
    }

    @Test
    void testReflexiveSymmetricTransitive() {
        Length a = new Length(1.0, LengthUnit.YARDS);   // 36 inches
        Length b = new Length(3.0, LengthUnit.FEET);    // 36 inches
        Length c = new Length(36.0, LengthUnit.INCHES); // 36 inches

        // reflexive
        assertEquals(a, a);
        // symmetric
        assertEquals(a, b);
        assertEquals(b, a);
        // transitive
        assertEquals(a, c);
        assertEquals(b, c);
    }

    // --------------------
    // UC5: Conversion Tests
    // --------------------

    private static final double EPS = 1e-6;

    @Test
    void testConversion_FeetToInches() {
        assertEquals(12.0, Length.convert(1.0, LengthUnit.FEET, LengthUnit.INCHES), EPS);
    }

    @Test
    void testConversion_InchesToFeet() {
        assertEquals(2.0, Length.convert(24.0, LengthUnit.INCHES, LengthUnit.FEET), EPS);
    }

    @Test
    void testConversion_YardsToInches() {
        assertEquals(36.0, Length.convert(1.0, LengthUnit.YARDS, LengthUnit.INCHES), EPS);
    }

    @Test
    void testConversion_CentimetersToInches() {
        // With 0.393701 as factor, tolerance 1e-3 is safer for 2.54 cm ≈ 1.0 in
        assertEquals(1.0, Length.convert(2.54, LengthUnit.CENTIMETERS, LengthUnit.INCHES), 1e-3);
    }

    @Test
    void testInstanceConversion() {
        Length l = new Length(3.0, LengthUnit.FEET);
        Length result = l.convertTo(LengthUnit.INCHES);
        assertEquals(36.0, result.getValue(), EPS);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    // --------------------
    // UC6: Addition Tests (result unit = unit of first operand)
    // --------------------

    @Test
    void testAddition_SameUnit_FeetPlusFeet() {
        Length a = new Length(1.0, LengthUnit.FEET);
        Length b = new Length(2.0, LengthUnit.FEET);
        Length r = a.add(b);
        assertEquals(LengthUnit.FEET, r.getUnit());
        assertEquals(3.0, r.getValue(), EPS);
    }

    @Test
    void testAddition_SameUnit_InchPlusInch() {
        Length a = new Length(6.0, LengthUnit.INCHES);
        Length b = new Length(6.0, LengthUnit.INCHES);
        Length r = a.add(b);
        assertEquals(LengthUnit.INCHES, r.getUnit());
        assertEquals(12.0, r.getValue(), EPS);
    }

    @Test
    void testAddition_CrossUnit_FeetPlusInches() {
        Length a = new Length(1.0, LengthUnit.FEET);
        Length b = new Length(12.0, LengthUnit.INCHES);
        Length r = a.add(b);
        assertEquals(LengthUnit.FEET, r.getUnit());
        assertEquals(2.0, r.getValue(), EPS);
    }

    @Test
    void testAddition_CrossUnit_InchPlusFeet() {
        Length a = new Length(12.0, LengthUnit.INCHES);
        Length b = new Length(1.0, LengthUnit.FEET);
        Length r = a.add(b);
        assertEquals(LengthUnit.INCHES, r.getUnit());
        assertEquals(24.0, r.getValue(), EPS);
    }

    @Test
    void testAddition_CrossUnit_YardPlusFeet() {
        Length a = new Length(1.0, LengthUnit.YARDS); // 36 in
        Length b = new Length(3.0, LengthUnit.FEET);  // 36 in
        Length r = a.add(b);
        assertEquals(LengthUnit.YARDS, r.getUnit());
        assertEquals(2.0, r.getValue(), EPS);
    }

    @Test
    void testAddition_CrossUnit_CentimeterPlusInch() {
        Length a = new Length(2.54, LengthUnit.CENTIMETERS);
        Length b = new Length(1.0, LengthUnit.INCHES);
        Length r = a.add(b);
        assertEquals(LengthUnit.CENTIMETERS, r.getUnit());
        assertEquals(5.08, r.getValue(), 1e-2);
    }

    @Test
    void testAddition_Commutativity_PhysicalEquality() {
        Length a = new Length(1.0, LengthUnit.FEET);
        Length b = new Length(12.0, LengthUnit.INCHES);

        Length r1 = a.add(b); // 2 FEET
        Length r2 = b.add(a); // 24 INCHES

        // Though units differ, they represent the same physical length.
        assertEquals(r1, r2);
    }

    @Test
    void testAddition_WithZero() {
        Length a = new Length(5.0, LengthUnit.FEET);
        Length z = new Length(0.0, LengthUnit.INCHES);
        Length r = a.add(z);
        assertEquals(LengthUnit.FEET, r.getUnit());
        assertEquals(5.0, r.getValue(), EPS);
    }

    @Test
    void testAddition_NegativeValue() {
        Length a = new Length(5.0, LengthUnit.FEET);
        Length b = new Length(-2.0, LengthUnit.FEET);
        Length r = a.add(b);
        assertEquals(LengthUnit.FEET, r.getUnit());
        assertEquals(3.0, r.getValue(), EPS);
    }

    @Test
    void testAddition_Null_Throws() {
        Length a = new Length(1.0, LengthUnit.FEET);
        assertThrows(IllegalArgumentException.class, () -> a.add(null));
    }

    @Test
    void testAddition_LargeValues() {
        Length a = new Length(1_000_000.0, LengthUnit.FEET);
        Length b = new Length(1_000_000.0, LengthUnit.FEET);
        Length r = a.add(b);
        assertEquals(LengthUnit.FEET, r.getUnit());
        assertEquals(2_000_000.0, r.getValue(), EPS);
    }

    @Test
    void testAddition_SmallValues() {
        Length a = new Length(0.001, LengthUnit.FEET);
        Length b = new Length(0.002, LengthUnit.FEET);
        Length r = a.add(b);
        assertEquals(LengthUnit.FEET, r.getUnit());
        assertEquals(0.003, r.getValue(), EPS);
    }
}