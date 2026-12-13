package com.java.InputOutput;

import java.util.Scanner;

public class SquareNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int square = number * number;

        System.out.println("Square of " + number + " is: " + square);

        sc.close();

	}

}
