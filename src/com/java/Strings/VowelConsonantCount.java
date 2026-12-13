package com.java.Strings;

public class VowelConsonantCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name = "Java Programming";

        int vowels = 0;
        int consonants = 0;

        name = name.toLowerCase();

        for (int i = 0; i < name.length(); i++) {

            char ch = name.charAt(i);

            if (Character.isLetter(ch)) {

                if (ch == 'a' || ch == 'e' || ch == 'i'
                        || ch == 'o' || ch == 'u') {

                    vowels++;

                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Vowels = " + vowels);

        System.out.println("Consonants = " + consonants);


	}

}
