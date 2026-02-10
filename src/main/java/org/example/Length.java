package org.example;

import java.util.Objects;

public class Length {

    private final double value;
    private final LengthUnit unit;

    private static final double EPSILON = 0.0001;

    public Length(double value, LengthUnit unit) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        this.value = value;
        this.unit = unit;
    }

    // UC4: Convert value to base unit (inches)
    public double toInches() {
        return value * unit.getConversionFactor();
    }

    // -------------------- UC5 ADDITIONS START --------------------

    /**
     * UC5: Convert a numeric value from sourceUnit to targetUnit using the base unit (inches).
     * Steps:
     *  1) valueInInches = value * sourceUnit.getConversionFactor()
     *  2) targetValue   = valueInInches / targetUnit.getConversionFactor()
     */
    public static double convert(double value, LengthUnit sourceUnit, LengthUnit targetUnit) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        if (sourceUnit == null || targetUnit == null) {
            throw new IllegalArgumentException("Source/Target unit cannot be null");
        }
        double valueInInches = value * sourceUnit.getConversionFactor();
        return valueInInches / targetUnit.getConversionFactor();
    }

    /**
     * UC5: Convert this Length instance to the target unit and return a NEW Length.
     * Preserves immutability.
     */
    public Length convertTo(LengthUnit targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double convertedValue = convert(this.value, this.unit, targetUnit);
        return new Length(convertedValue, targetUnit);
    }

    // Helpful for tests/UI
    public double getValue() {
        return value;
    }

    public LengthUnit getUnit() {
        return unit;
    }

    // -------------------- UC5 ADDITIONS END --------------------

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Length)) return false;

        Length other = (Length) obj;
        return Math.abs(this.toInches() - other.toInches()) < EPSILON;
    }

    @Override
    public int hashCode() {
        return Objects.hash(Math.round(toInches() / EPSILON));
    }
}