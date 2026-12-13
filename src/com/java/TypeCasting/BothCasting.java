package com.java.TypeCasting;

public class BothCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Widening Casting
        int num1 = 100;

        double result1 = num1;

        System.out.println("Widening Casting:");
        System.out.println("Integer: " + num1);
        System.out.println("Double: " + result1);

        // Narrowing Casting
        double num2 = 99.99;

        int result2 = (int) num2;

        System.out.println("\nNarrowing Casting:");
        System.out.println("Double: " + num2);
        System.out.println("Integer: " + result2);

	}

}
