package com.Program;

import java.util.Scanner;

public class ArmstrongNum {
	public static void main(String[] args) {

		System.out.println("Enter Number");
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();

		int temp = n;

		int count = 0;

		while (n > 0) {
			count++;
			n /= 10;
		}
		n = temp;
		int sum = 0;

		while (n > 0) {
			int d = n % 10;

			int prod = 1;
			for (int i = 1; i <= count; i++) {
				prod *= d;
			}
			sum += prod;
			n /= 10;
		}
		if (sum == temp) {
			System.out.println("Armstrong Number");
		} else {
			System.out.println("Not Armstron Number");
		}
	}
}
