package com.java.TypeCasting;

public class ImplicitAndExplicitCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Automatically converts int into double:");
        int a = 100;
        // Automatically converts int into double
        double b = a;
        System.out.println("Integer Value: " + a);
        System.out.println("Double Value: " + b);


        System.out.println("Manually converts double into int:");
        double d = 100.75;
        // Manually converts double into int
        int i = (int) d;
        System.out.println("Double Value: " + d);
        System.out.println("Integer Value: " + i);

	}

}
