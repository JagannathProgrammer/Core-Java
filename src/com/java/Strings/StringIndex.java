package com.java.Strings;

public class StringIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name = "Programming";

        int first = name.indexOf('m');

        int last = name.lastIndexOf('m');

        System.out.println("First index of m: " + first);

        System.out.println("Last index of m: " + last);

	}

}
