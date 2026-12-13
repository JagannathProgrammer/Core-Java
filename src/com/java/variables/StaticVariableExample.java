package com.java.variables;

class NewStudent {

    int rollNo;
    String name;

    static String college = "ABC College";

    void display() {

        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("College: " + college);

    }
}
public class StaticVariableExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		NewStudent s1 = new NewStudent();

        s1.rollNo = 101;
        s1.name = "Rahul";

        NewStudent s2 = new NewStudent();

        s2.rollNo = 102;
        s2.name = "Amit";

        s1.display();

        System.out.println("----------------");

        s2.display();
		

	}

}
