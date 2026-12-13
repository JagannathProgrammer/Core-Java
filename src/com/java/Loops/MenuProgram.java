package com.java.Loops;

import java.util.Scanner;

public class MenuProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Print Hello");
            System.out.println("2. Print Java");
            System.out.println("3. Print Welcome");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Hello!");
                    break;

                case 2:
                    System.out.println("Java Programming");
                    break;

                case 3:
                    System.out.println("Welcome to Java");
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();

	}

}
