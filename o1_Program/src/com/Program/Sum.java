package com.Program;

import java.util.Scanner;

public class Sum {
	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);

		System.err.println("Start ");
		int start = scn.nextInt();

		System.out.println("End");
		int end = scn.nextInt();

		int sum = 0;
		System.out.print("Sum of num : ");
		for (int i = start; i <= end; i++) {
			sum = sum + i;
			System.out.println(sum);
		}
		System.out.println("==");
		System.out.println(sum);
	}

}
