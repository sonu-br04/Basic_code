package com.Conditional_Statement;

import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {

		System.out.println("Enter a Num");
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();

		if (n % 2 == 0) {
			System.out.println("Even Num");
		} else {
			System.out.println("Odd Num");
		}
	}
}
