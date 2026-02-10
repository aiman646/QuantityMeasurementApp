package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    // --------------------
    // Existing UC1 tests (Feet class)
    // --------------------
    @Test
    public void testFeetEquality_SameValue() {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);

        assertTrue(feet1.equals(feet2), "1.0 ft should be equal to 1.0 ft");
    }

    @Test
    public void testFeetEquality_DifferentValue() {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(2.0);

        assertFalse(feet1.equals(feet2), "1.0 ft should not be equals to 2.0 ft");
    }

    @Test
    public void testFeetEquality_NullComparision() {
        Feet feet = new Feet(1.0);

        assertFalse(feet.equals(null), "feet should not be equals to null");
    }

    @Test
    public void testFeetEquality_NonNumericInput() {
        Feet feet = new Feet(1.0);
        String nonNumeric = "1.0";

        assertFalse(feet.equals(nonNumeric), "Feet value should not be non numeric value");
    }

    @Test
    public void testFeetEquality_SameReference() {
        Feet feet = new Feet(1.0);
        assertTrue(feet.equals(feet), "Object should be equals to itself");
    }

    // --------------------
    // UC2/UC3 tests (Length class)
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
        Length feet = new Length(1.0, LengthUnit.FEET);
        Length inches = new Length(12.0, LengthUnit.INCHES);
        assertEquals(feet, inches);
    }

    @Test
    void testDifferentValues_NotEqual_UsingLength() {
        Length feet = new Length(1.0, LengthUnit.FEET);
        Length inches = new Length(10.0, LengthUnit.INCHES);
        assertNotEquals(feet, inches);
    }

    // --------------------
    // UC4 tests (Extended Unit Support: YARDS & CENTIMETERS)
    // --------------------

    @Test
    void testYardEquality_SameValue() {
        Length y1 = new Length(1.0, LengthUnit.YARDS);
        Length y2 = new Length(1.0, LengthUnit.YARDS);
        assertEquals(y1, y2);
    }

    @Test
    void testYardEquality_DifferentValue() {
        Length y1 = new Length(1.0, LengthUnit.YARDS);
        Length y2 = new Length(2.0, LengthUnit.YARDS);
        assertNotEquals(y1, y2);
    }

    @Test
    void testYardToFeet_EquivalentValue() {
        // 1 yard = 3 feet
        Length yard = new Length(1.0, LengthUnit.YARDS);
        Length feet = new Length(3.0, LengthUnit.FEET);
        assertEquals(yard, feet);
    }

    @Test
    void testFeetToYard_EquivalentValue() {
        // symmetry check
        Length feet = new Length(3.0, LengthUnit.FEET);
        Length yard = new Length(1.0, LengthUnit.YARDS);
        assertEquals(feet, yard);
    }

    @Test
    void testYardToInches_EquivalentValue() {
        // 1 yard = 36 inches
        Length yard = new Length(1.0, LengthUnit.YARDS);
        Length inches = new Length(36.0, LengthUnit.INCHES);
        assertEquals(yard, inches);
    }

    @Test
    void testInchesToYard_EquivalentValue() {
        // symmetry check
        Length inches = new Length(36.0, LengthUnit.INCHES);
        Length yard = new Length(1.0, LengthUnit.YARDS);
        assertEquals(inches, yard);
    }

    @Test
    void testYardToFeet_NotEquivalentValue() {
        Length yard = new Length(1.0, LengthUnit.YARDS);
        Length feet = new Length(2.0, LengthUnit.FEET);
        assertNotEquals(yard, feet);
    }

    @Test
    void testCentimeterToInches_EquivalentValue() {
        // 1 cm = 0.393701 inches
        Length cm = new Length(1.0, LengthUnit.CENTIMETERS);
        Length inches = new Length(0.393701, LengthUnit.INCHES);
        assertEquals(cm, inches);
    }

    @Test
    void testCentimeterToFeet_NotEquivalentValue() {
        Length cm = new Length(1.0, LengthUnit.CENTIMETERS);
        Length feet = new Length(1.0, LengthUnit.FEET);
        assertNotEquals(cm, feet);
    }

    @Test
    void testReflexiveSymmetricTransitiveProperty() {
        Length a = new Length(1.0, LengthUnit.YARDS);
        Length b = new Length(3.0, LengthUnit.FEET);
        Length c = new Length(36.0, LengthUnit.INCHES);

        // reflexive
        assertEquals(a, a);

        // symmetric
        assertEquals(a, b);
        assertEquals(b, a);

        // transitive
        assertEquals(b, c);
        assertEquals(a, c);
    }

    @Test
    void testNullComparison_ShouldReturnFalse() {
        Length yard = new Length(1.0, LengthUnit.YARDS);
        assertNotEquals(yard, null);
    }

    @Test
    void testCrossUnitEqualityComplexScenario() {
        // Example: 2 yards == 6 feet == 72 inches
        Length yards = new Length(2.0, LengthUnit.YARDS);
        Length feet = new Length(6.0, LengthUnit.FEET);
        Length inches = new Length(72.0, LengthUnit.INCHES);

        assertEquals(yards, feet);
        assertEquals(feet, inches);
        assertEquals(yards, inches);
    }

    // --------------------
    // UC5 tests (Unit-to-Unit Conversion returning numeric result)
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
    void testConversion_InchesToYards() {
        assertEquals(2.0, Length.convert(72.0, LengthUnit.INCHES, LengthUnit.YARDS), EPS);
    }

    @Test
    void testConversion_CentimetersToInches() {
        // With factor 0.393701, allow slightly relaxed tolerance: 2.54 cm ≈ 1.0 inch
        assertEquals(1.0, Length.convert(2.54, LengthUnit.CENTIMETERS, LengthUnit.INCHES), 1e-3);
    }

    @Test
    void testConversion_FeetToYards() {
        assertEquals(2.0, Length.convert(6.0, LengthUnit.FEET, LengthUnit.YARDS), EPS);
    }

    @Test
    void testConversion_RoundTrip_PreservesValue() {
        double v = 5.5;
        double toInches = Length.convert(v, LengthUnit.FEET, LengthUnit.INCHES);
        double backToFeet = Length.convert(toInches, LengthUnit.INCHES, LengthUnit.FEET);
        assertEquals(v, backToFeet, EPS);
    }

    @Test
    void testConversion_ZeroValue() {
        assertEquals(0.0, Length.convert(0.0, LengthUnit.FEET, LengthUnit.INCHES), EPS);
    }

    @Test
    void testConversion_NegativeValue() {
        assertEquals(-12.0, Length.convert(-1.0, LengthUnit.FEET, LengthUnit.INCHES), EPS);
    }

    @Test
    void testConversion_InvalidUnit_Throws() {
        assertThrows(IllegalArgumentException.class,
                () -> Length.convert(1.0, null, LengthUnit.INCHES));
        assertThrows(IllegalArgumentException.class,
                () -> Length.convert(1.0, LengthUnit.FEET, null));
    }

    @Test
    void testConversion_NaNOrInfinite_Throws() {
        assertThrows(IllegalArgumentException.class,
                () -> Length.convert(Double.NaN, LengthUnit.FEET, LengthUnit.INCHES));
        assertThrows(IllegalArgumentException.class,
                () -> Length.convert(Double.POSITIVE_INFINITY, LengthUnit.FEET, LengthUnit.INCHES));
        assertThrows(IllegalArgumentException.class,
                () -> Length.convert(Double.NEGATIVE_INFINITY, LengthUnit.FEET, LengthUnit.INCHES));
    }

    @Test
    void testInstanceConversion_convertTo() {
        Length length = new Length(3.0, LengthUnit.FEET);
        Length converted = length.convertTo(LengthUnit.INCHES);
        assertEquals(36.0, converted.getValue(), EPS);
        assertEquals(LengthUnit.INCHES, converted.getUnit());
    }
}