package com.Conditional_Statement;

import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Year");
		int year = scn.nextInt();

		if (year % 400 == 0 || (year % 100 != 0 && year % 4 == 0)) {
			System.out.println("Leap Year");
		} else {
			System.out.println("Not a Leap Year");
		}
	}
}
