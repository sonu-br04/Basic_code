package com.ProgramQuestion;

import java.util.Scanner;

public class PalindromNumberRange {
	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);
		int start = scn.nextInt();
		int end = scn.nextInt();

		System.out.print("Palindrom Number = ");
		for (int n = start; n <= end; n++) {

			int temp = n;
			int rev = 0;

			while (temp > 0) {
				int d = temp % 10;
				rev = (rev * 10) + d;
				temp = temp / 10;
			}
			if (n == rev) {
				System.out.print(n + " ");
			}

		}

	}
}
