package com.Program;

import java.util.Scanner;

public class OddOrEvenRange {
	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);

		System.out.println("Enter Start");
		int start = scn.nextInt();

		System.out.println("Enter End");
		int end = scn.nextInt();

		System.out.print("Even Number");
		for (int i = start; i <= end; i++) {
			if (i % 2 == 0) {
				System.out.print(i + " ");
			}
		}
		System.out.println("Odd Number");
		for (int i = start; i <= end; i++) {
			if (i % 2 != 0) {
				System.out.print(i + " ");
			}
		}
	}
}
