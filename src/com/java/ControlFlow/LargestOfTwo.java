package com.java.ControlFlow;

import java.util.Scanner;

public class LargestOfTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (a > b) {
            System.out.println("First number is largest: " + a);
        } else if (b > a) {
            System.out.println("Second number is largest: " + b);
        } else {
            System.out.println("Both numbers are equal");
        }

        sc.close();

	}

}
