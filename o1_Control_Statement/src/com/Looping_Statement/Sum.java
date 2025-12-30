package com.Looping_Statement;

import java.util.Scanner;

public class Sum {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter a Num");
		int n = scn.nextInt();
		int sum = 0;

		for (int i = 1; i <= n; i++) {
			sum = sum + i;
			// System.out.println(sum);
		}
		System.out.println(sum);
	}

}
