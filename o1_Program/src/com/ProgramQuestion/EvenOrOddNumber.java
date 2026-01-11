package com.ProgramQuestion;

import java.util.Scanner;

public class EvenOrOddNumber {
	public static void main(String[] args) {

		System.out.println("Enter Number");
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();

		if (n % 2 == 0) {
			System.out.println(n + " is Even Number");
		} else {
			System.out.println(n + " is Odd Number");
		}

	}
}
