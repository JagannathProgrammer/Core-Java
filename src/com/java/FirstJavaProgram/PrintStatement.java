package com.java.FirstJavaProgram;

public class PrintStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// 1. Print Hello World using println().
		System.out.println("Hello World");
		
		// 2. Print your personal information using println().
		System.out.println("Name       : Jagannath Karmakar");
        System.out.println("City       : Kolkata");
        System.out.println("Country    : India");
        System.out.println("Profession : Java Developer");
        System.out.println("Language   : Java");
		
		// 3. Print your name and city using print().
		System.out.print("Name: Jagannath ");
		System.out.print("City: Balurghat ");
		
		// 4. Display student details using printf().
		String name = "Jagannath";
        int rollNo = 101;
        int age = 22;
        double marks = 85.50;

        System.out.printf("Student Name : %s%n", name);
        System.out.printf("Roll Number  : %d%n", rollNo);
        System.out.printf("Age          : %d%n", age);
        System.out.printf("Marks        : %.2f%n", marks);
		
		// 5. Print numbers from 1 to 10.
        for(int i=0; i<=10; i++) {
        	System.out.println(i);
        }
        
        // 6. Write a Program to Add Two Numbers
        int a = 10;
        int b = 20;

        int sum = a + b;

        System.out.println("First Number: " + a);
        System.out.println("Second Number: " + b);
        System.out.println("Addition: " + sum);
        
        // 7. Write a Program to Subtract Two Numbers
        int aa = 50;
        int bb = 20;

        int result = aa - bb;

        System.out.println("First Number: " + aa);
        System.out.println("Second Number: " + bb);
        System.out.println("Subtraction: " + result);
		
        // 8. Write a Program to Multiply Two Numbers
        int c = 10;
        int d = 5;

        int result1 = c * d;

        System.out.println("First Number: " + c);
        System.out.println("Second Number: " + d);
        System.out.println("Multiplication: " + result1);
        
        // 9. Write a Program using Single-line and Multi-line Comments
        // This is a single-line comment
        System.out.println("Welcome to Java");

        /*
         This is a multi-line comment.
         We can write multiple lines here.
         */
        System.out.println("Learning Java Programming");

        /**
         * This is a documentation comment.
         */
        System.out.println("Java is easy to learn");

	}

}
