package com.java.Strings;

public class StringBufferExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StringBuffer sb = new StringBuffer("Java");

        System.out.println("Original: " + sb);

        // Append
        sb.append(" Programming");

        System.out.println("After append: " + sb);

        // Insert
        sb.insert(5, "Core ");

        System.out.println("After insert: " + sb);

        // Reverse
        sb.reverse();

        System.out.println("After reverse: " + sb);

	}

}
