package com.Youtube;

import java.util.Scanner;

public class Lcm {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter first number: ");
		int a = sc.nextInt();

		System.out.print("Enter second number: ");
		int b = sc.nextInt();

		int n = (a > b) ? a : b; // start from bigger number
		int i = n;

		while (true) {
			if (n % a == 0 && n % b == 0) {
				break; // LCM found
			}
			n = n + i;
		}

		System.out.println("LCM = " + n);
	}
}
