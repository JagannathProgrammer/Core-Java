

package com.java.variables;

class Students {

    int rollNo;
    String name;
    String city;

    void display() {

        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("City: " + city);

        System.out.println("----------------");

    }
}
public class TwoStudentObjects {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Students s1 = new Students();

        s1.rollNo = 101;
        s1.name = "Rahul";
        s1.city = "Pune";

        Students s2 = new Students();

        s2.rollNo = 102;
        s2.name = "Amit";
        s2.city = "Mumbai";

        s1.display();
        s2.display();

	}

}
