package com.tnsif.constructorprogram;

public class Conexample {
    Conexample(int i) {
        System.out.println("constructor with 1 parameter");
    }

    Conexample(int i, int j) {
        System.out.println("constructor with 2 parameters");
    }

    Conexample(int i, String g, float w) {
        System.out.println("constructor with 3 parameters");
    }

    public static void main(String[] args) {
        Conexample c1 = new Conexample(7, 9);
        Conexample c2 = new Conexample(5);
        Conexample c3 = new Conexample(7, "rash", 9.7f);  // ✅ works now
    }
}



