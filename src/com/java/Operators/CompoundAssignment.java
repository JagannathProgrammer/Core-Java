package com.java.Operators;

public class CompoundAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a = 10;

        a += 5;
        System.out.println("After += : " + a);

        a -= 3;
        System.out.println("After -= : " + a);

        a *= 2;
        System.out.println("After *= : " + a);

        a /= 4;
        System.out.println("After /= : " + a);

        a %= 3;
        System.out.println("After %= : " + a);

        a &= 3;
        System.out.println("After &= : " + a);

        a |= 4;
        System.out.println("After |= : " + a);

        a ^= 2;
        System.out.println("After ^= : " + a);

        a <<= 1;
        System.out.println("After <<= : " + a);

        a >>= 1;
        System.out.println("After >>= : " + a);

        a >>>= 1;
        System.out.println("After >>>= : " + a);

	}

}
