package org.example;

public class Feet {
    private final double value;

    public Feet(double value){
        this.value = value;

    }

    @Override
    public boolean equals(Object obj){
        if(this==obj) return true;
        if(obj==null || !(obj instanceof Feet)) return false;

        Feet other = (Feet) obj;
        return Double.compare(this.value, other.value) == 0;
    }

    public static void main(String[] args) {
        System.out.println("hello");
    }
}
