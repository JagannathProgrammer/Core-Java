package com.java.Arrays;

public class SmallestElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] numbers = {25, 80, 15, 90, 45};

        int smallest = numbers[0];

        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] < smallest) {
                smallest = numbers[i];
            }
        }

        System.out.println("Smallest number = " + smallest);

	}

}
