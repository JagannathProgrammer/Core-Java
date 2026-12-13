package com.java.Methods;

public class RecursiveFactorial {
	
	static int factorial(int number) {

        if (number == 0 || number == 1) {
            return 1;
        }

        return number * factorial(number - 1);
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int result = factorial(5);

        System.out.println("Factorial = " + result);

	}

}
