package com.java.variables;

public class InstanceDefaultValues {
	
	int number;
    double decimal;
    float percentage;
    char character;
    boolean status;
    String name;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		InstanceDefaultValues obj = new InstanceDefaultValues();

	        System.out.println("Integer: " + obj.number);
	        System.out.println("Double: " + obj.decimal);
	        System.out.println("Float: " + obj.percentage);
	        System.out.println("Character: [" + obj.character + "]");
	        System.out.println("Boolean: " + obj.status);
	        System.out.println("String: " + obj.name);

		
	}

}
