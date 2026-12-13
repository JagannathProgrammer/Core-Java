package com.java.Strings;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name = "Java";

        String reverse = "";

        for (int i = name.length() - 1; i >= 0; i--) {

            reverse = reverse + name.charAt(i);
        }

        System.out.println("Original: " + name);

        System.out.println("Reverse: " + reverse);

	}

}
