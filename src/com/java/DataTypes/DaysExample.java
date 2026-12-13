package com.java.DataTypes;

enum Days {

    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY

}
public class DaysExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Days today = Days.MONDAY;

        System.out.println("Today: " + today);

        System.out.println("All Days:");

        for (Days day : Days.values()) {

            System.out.println(day);

        }
		
		

	}

}
