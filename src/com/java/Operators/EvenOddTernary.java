package com.java.Operators;

public class EvenOddTernary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int number = 25;

        String result = (number % 2 == 0)
                ? "Even Number"
                : "Odd Number";

        System.out.println(result);

	}

}
