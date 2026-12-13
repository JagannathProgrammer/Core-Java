package com.java.Arrays;

import java.util.Scanner;

public class TwoDArrayInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);

        int[][] numbers = new int[2][3];

        System.out.println("Enter 6 numbers:");

        // Taking input
        for (int i = 0; i < numbers.length; i++) {

            for (int j = 0; j < numbers[i].length; j++) {

                numbers[i][j] = sc.nextInt();
            }
        }

        // Printing array
        System.out.println("2D Array:");

        for (int i = 0; i < numbers.length; i++) {

            for (int j = 0; j < numbers[i].length; j++) {

                System.out.print(numbers[i][j] + " ");
            }

            System.out.println();
        }

        sc.close();


	}

}
