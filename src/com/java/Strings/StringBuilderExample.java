package com.java.Strings;

public class StringBuilderExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StringBuilder sb = new StringBuilder("Java");

        System.out.println("Original: " + sb);

        // Append
        sb.append(" Programming");

        System.out.println("After append: " + sb);

        // Delete
        sb.delete(4, 16);

        System.out.println("After delete: " + sb);

        // Replace
        sb.replace(0, 4, "Python");

        System.out.println("After replace: " + sb);

	}

}
