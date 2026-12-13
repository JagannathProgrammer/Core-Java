package com.java.InputOutput;

import java.util.Scanner;

public class PrintfExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter student age: ");
        int age = sc.nextInt();

        System.out.print("Enter student marks: ");
        double marks = sc.nextDouble();

        System.out.println("\n----- Student Report -----");

        System.out.printf("Name  : %s%n", name);
        System.out.printf("Age   : %d%n", age);
        System.out.printf("Marks : %.2f%n", marks);

        sc.close();

	}

}
