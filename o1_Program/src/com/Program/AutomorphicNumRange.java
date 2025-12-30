package com.Program;

import java.util.Scanner;

public class AutomorphicNumRange {

	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);

		System.out.println("Enter Start");
		int start = scn.nextInt();

		System.out.println("Enter End");
		int end = scn.nextInt();

		System.out.println("Automorphic numbers are:");

		for (int n = start; n <= end; n++) {

			int square = n * n;
			int temp = n;
			boolean isAutomorphic = true;

			while (temp > 0) {
				if (temp % 10 != square % 10) {
					isAutomorphic = false;
					break;
				}
				temp /= 10;
				square /= 10;
			}

			if (isAutomorphic) {
				System.out.print(n + " ");
			}
		}
	}
}
