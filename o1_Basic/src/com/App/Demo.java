package com.App;

//public class Demo {
import java.util.Scanner;

public class Demo {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();
		// You can change this value to adjust the size

		// Upper half of the butterfly
		for (int i = 1; i <= n; i++) {
			// stars
			for (int j = 1; j <= i; j++) {
				System.out.print("*");
			}

			// spaces
			for (int j = 1; j <= 2 * (n - i); j++) {
				System.out.print(" ");
			}

			// stars
			for (int j = 1; j <= i; j++) {
				System.out.print("*");
			}
			System.out.println(); // Move to the next line
		}

		// Lower half of the butterfly (mirrored)
		// Starts from n-1 to avoid a repeated middle row
		for (int i = n - 1; i >= 1; i--) {
			// stars
			for (int j = 1; j <= i; j++) {
				System.out.print("*");
			}

			// spaces
			for (int j = 1; j <= 2 * (n - i); j++) {
				System.out.print(" ");
			}

			// stars
			for (int j = 1; j <= i; j++) {
				System.out.print("*");
			}
			System.out.println(); // Move to the next line
		}
	}
}
