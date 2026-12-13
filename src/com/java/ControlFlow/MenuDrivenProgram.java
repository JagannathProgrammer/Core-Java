package com.java.ControlFlow;

import java.util.Scanner;

public class MenuDrivenProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);

        System.out.println("===== MAIN MENU =====");
        System.out.println("1. Check Even or Odd");
        System.out.println("2. Check Positive or Negative");
        System.out.println("3. Find Square");
        System.out.println("4. Exit");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter a number: ");
                int num1 = sc.nextInt();

                if (num1 % 2 == 0) {
                    System.out.println("Even number");
                } else {
                    System.out.println("Odd number");
                }
                break;

            case 2:
                System.out.print("Enter a number: ");
                int num2 = sc.nextInt();

                if (num2 > 0) {
                    System.out.println("Positive number");
                } else if (num2 < 0) {
                    System.out.println("Negative number");
                } else {
                    System.out.println("Zero");
                }
                break;

            case 3:
                System.out.print("Enter a number: ");
                int num3 = sc.nextInt();

                System.out.println("Square: " + (num3 * num3));
                break;

            case 4:
                System.out.println("Thank you for using the program!");
                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();

	}

}
