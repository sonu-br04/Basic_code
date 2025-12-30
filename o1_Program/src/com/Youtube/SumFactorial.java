package com.Youtube;

import java.util.Scanner;

public class SumFactorial {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter a Number ");
		int n = scn.nextInt();
		int num = n;
		int sum = 0;

		while (num != 0) {
			int digit = num % 10;
			int fact = 1;
			for (int i = 1; i <= digit; i++) {
				fact = fact * i;
			}
			sum = sum + fact;
			num = num / 10;
		}
		System.out.println(sum);
	}
}
