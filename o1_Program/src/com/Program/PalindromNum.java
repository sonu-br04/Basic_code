package com.Program;

import java.util.Scanner;

public class PalindromNum {
	public static void main(String[] args) {

		System.out.println("Enter Number");
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();

		int temp = n;
		int reverse = 0;

		while (n > 0) {
			int digit = n % 10;
			reverse = (reverse * 10) + digit;
			n = n / 10;
		}
		if (temp == reverse) {
			System.out.println("Palindrom Number");
		} else {
			System.out.println("Not Palindrom number");
		}
	}
}
