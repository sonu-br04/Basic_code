package com.Youtube;

import java.util.Scanner;

public class SumOfDigitSingleDigit {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = sc.nextInt();

		// Repeat until number becomes single digit
		while (n > 9) {
			int sum = 0;

			// Calculate sum of digits
			while (n > 0) {
				int digit = n % 10; // get last digit
				sum = sum + digit; // add digit to sum
				n = n / 10; // remove last digit
			}

			n = sum; // assign sum back to num
		}

		System.out.println("Single digit sum = " + n);
	}
}
