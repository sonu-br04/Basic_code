package com.Program;

import java.util.Scanner;

public class oddOrEvenSum {
	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);

		System.out.println("Enter Start");
		int start = scn.nextInt();

		System.out.println("Enter End");
		int end = scn.nextInt();

		int evensum = 0;
		int oddsum = 0;

		// System.out.println("Even Number");
		for (int i = start; i <= end; i++) {
			if (i % 2 == 0) {
				evensum = evensum + i;
			}
			// System.out.println(evensum + " ");
		}
		// System.out.println("Odd Number");
		for (int i = start; i <= end; i++) {
			if (i % 2 != 0) {
				oddsum = oddsum + i;
			}
			// System.out.println(oddsum + " ");

		}
		System.out.println("Even Sum : " + evensum);
		System.out.println("Odd Sum : " + oddsum);
	}

}
