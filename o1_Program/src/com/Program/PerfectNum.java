package com.Program;

import java.util.Scanner;

public class PerfectNum {
	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();

		int sum = 0;

		for (int i = 1; i < n; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}
		}
		if (n == sum) {
			System.out.println("Perfect Number");
		} else {
			System.out.println("not PerFect Number");
		}
	}
}
