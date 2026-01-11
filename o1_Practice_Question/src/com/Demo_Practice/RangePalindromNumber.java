package com.Demo_Practice;

public class RangePalindromNumber {
	public static void main(String[] args) {

		int start = 1;
		int end = 200;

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
