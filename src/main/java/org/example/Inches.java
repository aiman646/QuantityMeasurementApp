package org.example;

public class Inches {
    private final Length length;

    public Inches(double value) {
        this.length = new Length(value, LengthUnit.INCHES);
    }

    public Length getLength() {
        return length;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;

        if (obj instanceof Inches) return this.length.equals(((Inches) obj).length);
        if (obj instanceof Feet) return this.length.equals(((Feet) obj).getLength());
        if (obj instanceof Yards) return this.length.equals(((Yards) obj).length);
        if (obj instanceof Centimeters) return this.length.equals(((Centimeters) obj).length);
        if (obj instanceof Length) return this.length.equals(obj);

        return false;
    }

    @Override
    public int hashCode() {
        return length.hashCode();
    }
}