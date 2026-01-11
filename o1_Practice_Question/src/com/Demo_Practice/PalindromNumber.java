package com.Demo_Practice;

import java.util.Scanner;

public class PalindromNumber {

	public static void main(String[] args) {

		System.out.println("Enter Number");
		Scanner scn = new Scanner(System.in);

		int n = scn.nextInt();
		int temp = n;
		int rev = 0;

		while (n > 0) {
			int d = n % 10;
			rev = (rev * 10) + d;
			n = n / 10;
		}
		if (temp == rev) {
			System.out.println("Palindrom Number");
		} else {
			System.out.println("Not Palindrom Number");
		}

	}
}
