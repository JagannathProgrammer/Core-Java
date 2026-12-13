package com.java.Methods;

public class MethodOverloadingAdd {
	
	static int add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }
	public static void main(String[] args) {
		
		System.out.println("Addition of two numbers: " + add(10, 20));

        System.out.println("Addition of three numbers: " + add(10, 20, 30));
		
	}

}
