package com.ProgramQuestion;

import java.util.Scanner;

public class PalindromNum { // 121 1331 1221
	public static void main(String[] args) {

		System.out.println("Enter Number");
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();

		int temp = n;
		int rev = 0;
		int digit;

		while (n > 0) {
			digit = n % 10;
			rev = (rev * 10) + digit;
			n = n / 10;
		}
		if (temp == rev) {
			System.out.println("Palindrom Number");
		} else {
			System.out.println("Not Palindrom Number");
		}
	}
}
