package com.java.TypeCasting;

public class DataLossExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		double num1 = 45.89;
        double num2 = 78.99;
        double num3 = -25.75;

        int result1 = (int) num1;
        int result2 = (int) num2;
        int result3 = (int) num3;

        System.out.println("Original: " + num1);
        System.out.println("Converted: " + result1);

        System.out.println("Original: " + num2);
        System.out.println("Converted: " + result2);

        System.out.println("Original: " + num3);
        System.out.println("Converted: " + result3);

	}

}
