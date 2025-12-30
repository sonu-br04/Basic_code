package com.Basic;

import java.util.Scanner;

public class ArmStrongNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number ::");
		int x = sc.nextInt();
		boolean ans = isArmStrong(x);
		if (ans) {
			System.out.println("ArmStrong Number::");
		} else {
			System.out.println("Not ArmStrong ::");
		}

	}

	public static boolean isArmStrong(int n) {
		int sum = 0;
		int temp = n;
		int count = 0;
		while (n > 0) {
			count++;
			n /= 10;

		}
		n = temp;
		while (temp > 0) {
			int d = temp % 10;
			sum = sum + (int) Math.pow(d, count);
			temp /= 10;
		}
		return sum == n;

	}

}
