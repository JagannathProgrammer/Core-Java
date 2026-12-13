
// 6. Create an Employee Program Using All Three Types of Variables
package com.java.variables;

class Employee {

    // Instance variables
    int employeeId;
    String employeeName;

    // Static variable
    static String company = "TCS";

    void display() {

        // Local variable
        double bonus = 5000.50;

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Company: " + company);
        System.out.println("Bonus: " + bonus);

    }
}
public class AllThreeTypesofVariables {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee e1 = new Employee();

        e1.employeeId = 101;
        e1.employeeName = "Rahul";

        Employee e2 = new Employee();

        e2.employeeId = 102;
        e2.employeeName = "Amit";

        e1.display();

        System.out.println("----------------");

        e2.display();
	}

}
