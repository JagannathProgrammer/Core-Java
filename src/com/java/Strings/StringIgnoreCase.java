package com.java.Strings;

public class StringIgnoreCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1 = "Java";
        String s2 = "JAVA";

        if (s1.equalsIgnoreCase(s2)) {
            System.out.println("Strings are equal.");
        } else {
            System.out.println("Strings are not equal.");
        }

	}

}
