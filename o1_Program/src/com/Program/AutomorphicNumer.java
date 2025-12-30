package com.Program;

import java.util.Scanner;

public class AutomorphicNumer {
	public static void main(String[] args) {

		System.out.println("Enter Number ");
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();

		int squre = n * n;
		int temp = n;

		boolean isAutomorphic = true;

		while (temp > 0) {
			if (temp % 10 != squre % 10) {
				isAutomorphic = false;
				break;
			}
			temp = temp / 10;
			squre = squre / 10;
		}
		if (isAutomorphic) {
			System.out.println(n + "  is Automorphic Number");
		} else {
			System.out.println(n + "  is Not Automorphic number");
		}
	}
}
