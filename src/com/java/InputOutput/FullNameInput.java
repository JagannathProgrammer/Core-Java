package com.java.InputOutput;

import java.util.Scanner;

public class FullNameInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter your full name: ");
        String fullName = sc.nextLine();

        System.out.println("Your full name is: " + fullName);

        sc.close();

	}

}
