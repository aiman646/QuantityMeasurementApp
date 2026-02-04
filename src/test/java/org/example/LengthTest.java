package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LengthTest {

    @Test
    void givenSameFeet_shouldReturnTrue() {
        Length l1 = new Length(1.0, LengthUnit.FEET);
        Length l2 = new Length(1.0, LengthUnit.FEET);

        assertEquals(l1, l2);
    }

    @Test
    void givenSameInches_shouldReturnTrue() {
        Length l1 = new Length(10.0, LengthUnit.INCHES);
        Length l2 = new Length(10.0, LengthUnit.INCHES);

        assertEquals(l1, l2);
    }

    @Test
    void givenFeetAndInches_shouldReturnTrue() {
        Length feet = new Length(1.0, LengthUnit.FEET);
        Length inches = new Length(12.0, LengthUnit.INCHES);

        assertEquals(feet, inches);
    }

    @Test
    void givenDifferentLengths_shouldReturnFalse() {
        Length feet = new Length(1.0, LengthUnit.FEET);
        Length inches = new Length(10.0, LengthUnit.INCHES);

        assertNotEquals(feet, inches);
    }

    @Test
    void givenNull_shouldReturnFalse() {
        Length length = new Length(1.0, LengthUnit.FEET);

        assertNotEquals(length, null);
    }
}
