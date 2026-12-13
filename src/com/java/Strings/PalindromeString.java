package com.java.Strings;

public class PalindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String original = "MADAM";

        String reverse = "";

        for (int i = original.length() - 1; i >= 0; i--) {

            reverse = reverse + original.charAt(i);
        }

        if (original.equals(reverse)) {
            System.out.println("Palindrome String");
        } else {
            System.out.println("Not a Palindrome String");
        }

	}

}
