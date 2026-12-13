package com.java.InputOutput;

import java.util.Scanner;

public class NextIntSolution {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter your age: ");
	        int age = sc.nextInt();

	        sc.nextLine(); // Consume leftover newline

	        System.out.print("Enter your name: ");
	        String name = sc.nextLine();

	        System.out.println("Age: " + age);
	        System.out.println("Name: " + name);

	        sc.close();

	}

}
