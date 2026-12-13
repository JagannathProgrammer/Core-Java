package com.java.Strings;

public class StringToCharArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name = "JAVA";

        char[] characters = name.toCharArray();

        System.out.println("Characters:");

        for (int i = 0; i < characters.length; i++) {
            System.out.println(characters[i]);
        }

	}

}
