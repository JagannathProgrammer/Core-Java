package com.java.InputOutput;

import java.util.Scanner;

public class AdditionInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter First Number: ");
		int a = sc.nextInt();
		System.out.print("Enter Second Number: ");
		int b = sc.nextInt();
		
		int sum = a+b;
		System.out.print("Addition: "+sum);
		
		sc.close();

	}

}
