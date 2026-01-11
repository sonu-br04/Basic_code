package com.ProgramQuestion;

import java.util.Scanner;

public class PrimeNumer {
	public static void main(String[] args) {
		System.out.println("Enter Number");
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();
		int count = 0;

		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				count++;

			}
		}
		if (count == 2) {
			System.out.println("Prime Number");
		} else {
			System.out.println("Not Prime Number");
		}
	}
}
