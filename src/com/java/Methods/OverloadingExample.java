package com.java.Methods;

public class OverloadingExample {
	
	void display(int number) {
        System.out.println("Integer: " + number);
    }

    void display(String text) {
        System.out.println("String: " + text);
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		OverloadingExample obj = new OverloadingExample();

        obj.display(100);
        obj.display("Hello Java");

	}

}
