package com.java.InputOutput;

import java.util.Scanner;

public class NameInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Name: ");
		String Name = sc.next();
		System.out.println("Your Name is : "+Name);
		sc.close();

	}

}
