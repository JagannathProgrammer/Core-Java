package com.java.Methods;

class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class OverridingExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dog obj = new Dog();

        obj.sound();

	}

}
