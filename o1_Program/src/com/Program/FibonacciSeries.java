package com.Program;

import java.util.Scanner;

public class FibonacciSeries {
	public static void main(String[] args) {

		System.out.println("Enter Nubmer");
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();

		int a = 0;
		int b = 1;
		int c;

		for (int i = 1; i <= n; i++) {

			System.out.print(a + " ");

			c = a + b;
			a = b;
			b = c;
		}
	}
}
