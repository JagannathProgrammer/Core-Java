
// 3. Create a Student Class Using Instance Variables

package com.java.variables;

class Student {

    int rollNo;
    String name;
    int age;

    void display() {

        System.out.println("Roll Number: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);

    }
}
public class InstanceVariablesExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Student s1 = new Student();

	        s1.rollNo = 101;
	        s1.name = "Jagannath";
	        s1.age = 22;

	        s1.display();

	}

}
