package com.ProgramQuestion;

import java.util.Scanner;

public class EvenOrOddRange {
	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);

		System.out.println("Start");
		int start = scn.nextInt();

		System.out.println("End");
		int end = scn.nextInt();

		System.out.print("Even number = ");
		for (int i = start; i <= end; i++) {
			if (i % 2 == 0) {
				System.out.print(i + " ");
			}
		}
		System.out.println();

		System.out.print("Odd number = ");
		for (int i = start; i <= end; i++) {
			if (i % 2 != 0) {
				System.out.print(i + " ");
			}
		}
	}
}
