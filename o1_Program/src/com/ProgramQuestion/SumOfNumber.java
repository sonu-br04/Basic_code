package com.ProgramQuestion;

import java.util.Scanner;

public class SumOfNumber {
	public static void main(String[] args) {
		System.out.println("Enter Number");
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();
		int sum = 0;

		while (n > 0) {
			int digit = n % 10;
			sum = sum + digit;
			n = n / 10;
		}
		System.out.println(sum);
	}
}
