package com.java.Methods;

public class RecursiveNumbers {
	
	static void printNumbers(int number) {

        if (number > 10) {
            return;
        }

        System.out.println(number);

        printNumbers(number + 1);
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		printNumbers(1);

	}

}
