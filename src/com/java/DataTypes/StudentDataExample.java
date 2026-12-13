package com.java.DataTypes;

class Student {

    int rollNo;
    String name;
    double marks;

}
public class StudentDataExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student s1 = new Student();

        s1.rollNo = 101;
        s1.name = "Jagannath";
        s1.marks = 85.5;

        System.out.println("Student Details");

        System.out.println("Roll Number: " + s1.rollNo);
        System.out.println("Name: " + s1.name);
        System.out.println("Marks: " + s1.marks);
	}

}
