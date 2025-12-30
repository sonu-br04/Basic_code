package com.Program;

import java.util.Scanner;

public class Factor {
	public static void main(String[] args) {

		System.out.println("Enter Number ");
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();

		System.out.println("Factor");
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				System.out.print(i + " , ");

			}
		}
	}
}
