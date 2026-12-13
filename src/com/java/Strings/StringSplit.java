package com.java.Strings;

public class StringSplit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String names = "Java,Python,C,C++";

        String[] languages = names.split(",");

        System.out.println("Programming Languages:");

        for (int i = 0; i < languages.length; i++) {
            System.out.println(languages[i]);
        }

	}

}
