package com.ProgramQuestion;

import java.util.Scanner;

public class SumOfNumberRange {
	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);

		int start = scn.nextInt();
		int end = scn.nextInt();
		int sum = 0;

		for (int i = start; i <= end; i++) {
			sum = sum + i;
		}
		System.out.println(sum);
	}
}
