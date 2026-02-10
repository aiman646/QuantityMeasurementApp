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

    // -------------------- UC5 (already added in previous step) --------------------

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

    public Length convertTo(LengthUnit targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double convertedValue = convert(this.value, this.unit, targetUnit);
        return new Length(convertedValue, targetUnit);
    }

    // -------------------- UC6 ADDITIONS START --------------------

    /**
     * UC6: Add another Length to this one.
     * - Sums in base (inches)
     * - Returns result in THIS instance's unit (unit of first operand)
     * - Preserves immutability by returning a new Length
     */
    public Length add(Length that) {
        if (that == null) {
            throw new IllegalArgumentException("Second operand (that) cannot be null");
        }
        double sumInInches = this.toInches() + that.toInches();
        double sumInThisUnit = sumInInches / this.unit.getConversionFactor();
        return new Length(sumInThisUnit, this.unit);
    }

    // -------------------- UC6 ADDITIONS END --------------------

    // Helpful for tests/UI
    public double getValue() { return value; }
    public LengthUnit getUnit() { return unit; }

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

    @Override
    public String toString() {
        return "Length{value=" + value + ", unit=" + unit + '}';
    }
}