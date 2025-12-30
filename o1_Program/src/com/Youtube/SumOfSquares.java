package com.Youtube;

import java.util.Scanner;

public class SumOfSquares {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter a Number ");
		int n = scn.nextInt();
		int sum = 0;
		int num = n;

		while (num != 0) {
			int digit = num % 10;
			sum = sum + (digit * digit);
			num = num / 10;
		}
		System.out.println(sum);
		// System.out.println("Sum of Squre of digit " + n + " is " + sum);
	}

}
