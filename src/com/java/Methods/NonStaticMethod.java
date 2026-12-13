package com.java.Methods;

public class NonStaticMethod {
	
	void displayStudent() {

        System.out.println("Student Name: Jagannath");
        System.out.println("Age: 22");
        System.out.println("Course: Java Full Stack");
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	        NonStaticMethod obj = new NonStaticMethod();

	        obj.displayStudent();
		
		

	}

}
