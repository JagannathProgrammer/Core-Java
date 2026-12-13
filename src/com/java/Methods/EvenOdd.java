package com.java.Methods;

public class EvenOdd {
	static void checkEvenOdd(int number) {
	
	if (number % 2 == 0) {
        System.out.println(number + " is Even");
    } else {
        System.out.println(number + " is Odd");
    }
}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		checkEvenOdd(10);
        checkEvenOdd(7);

	}

}
