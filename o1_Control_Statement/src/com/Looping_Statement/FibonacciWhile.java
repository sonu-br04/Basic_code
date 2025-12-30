package com.Looping_Statement;

import java.util.Scanner;

public class FibonacciWhile {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter a Num");
		int n = scn.nextInt();

		int a = 0;
		int b = 1;
		int c;

		while (a <= n) {
			// for (; a <= n;) {
			System.out.println(a + " ");
			c = a + b;
			a = b;
			b = c;
		}
	}
}
