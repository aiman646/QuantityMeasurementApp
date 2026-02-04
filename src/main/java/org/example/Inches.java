package org.example;

public class Inches {

    private final double value;

    public Inches(double value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Inches)) return false;

        Inches other = (Inches) obj;
        return Double.compare(this.value, other.value) == 0;
    }
}
