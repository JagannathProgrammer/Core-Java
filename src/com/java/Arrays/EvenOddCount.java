package com.java.Arrays;

public class EvenOddCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] numbers = {10, 15, 20, 25, 30, 35};

        int evenCount = 0;
        int oddCount = 0;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("Even numbers count = " + evenCount);
        System.out.println("Odd numbers count = " + oddCount);

	}

}
