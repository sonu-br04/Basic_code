package com.Demo_Practice;

import java.util.Scanner;

public class SumOfDigit {
	public static void main(String[] args) {

		System.out.println("Enter Digit");
		Scanner scn = new Scanner(System.in);

		int n = scn.nextInt();
		int sum = 0;

		while (n > 0) {
			sum = sum + (n % 10);
			n = n / 10;
		}
		System.out.println(sum);
	}
}
