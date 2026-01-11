package com.Demo_Practice;

public class SpyNumber {
	public static void main(String[] args) {

		int n = 1124;
		int temp = n;
		int sum = 0;
		int product = 1;

		while (temp > 0) {
			int d = temp % 10;
			sum = sum + d;
			product = product * d;
			temp = temp / 10;
		}
		if (sum == product) {
			System.out.println("Spy Number");
		} else {
			System.out.println("Not Spy Number");
		}
	}
}
