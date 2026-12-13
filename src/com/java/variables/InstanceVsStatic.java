package com.java.variables;

class Counter {

    // Instance variable
    int instanceCount = 0;

    // Static variable
    static int staticCount = 0;

    void increment() {

        instanceCount++;
        staticCount++;

    }

    void display() {

        System.out.println("Instance Count: " + instanceCount);
        System.out.println("Static Count: " + staticCount);

    }
}
public class InstanceVsStatic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Counter c1 = new Counter();
        Counter c2 = new Counter();

        c1.increment();
        c1.increment();

        c2.increment();

        System.out.println("Object 1:");
        c1.display();

        System.out.println("Object 2:");
        c2.display();
		
	}

}
