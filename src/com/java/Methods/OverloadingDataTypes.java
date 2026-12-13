package com.java.Methods;

public class OverloadingDataTypes {
	
	static void display(int number) {
        System.out.println("Integer: " + number);
    }

    static void display(double number) {
        System.out.println("Double: " + number);
    }

    static void display(String text) {
        System.out.println("String: " + text);
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		display(100);

        display(25.50);

        display("Java Programming");
	}

}
