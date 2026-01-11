package com.ProgramQuestion;

import java.util.Scanner;

public class PrimeNumberRange {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);

		System.out.println("Start");
		int start = scn.nextInt();

		System.out.println("End");
		int end = scn.nextInt();

		System.out.print("Prime numbers : ");
		for (int n = start; n <= end; n++) {
			boolean isPrime = true;

			if (n <= 1) {
				isPrime = false;

			} else {

				for (int i = 2; i <= n / 2; i++) {
					if (n % i == 0) {
						isPrime = false;
					}
				}
				if (isPrime) {
					System.out.print(n + " ");
				}
			}
		}
	}
}