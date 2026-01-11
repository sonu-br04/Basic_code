package com.ProgramQuestion;

import java.util.Scanner;

public class PrimeNumber_n2 {
	public static void main(String[] args) {
		System.out.println("Enter Number");
		Scanner scn = new Scanner(System.in);

		int n = scn.nextInt();
		boolean isPrime = true;

		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				isPrime = false;
				break;
			}
		}
		if (isPrime) {
			System.out.println("Prime Number");
		} else {
			System.out.println("Not Prime Number");
		}
	}
}
