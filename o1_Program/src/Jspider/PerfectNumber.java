package Jspider;

import java.util.Scanner;

public class PerfectNumber {
	public static void main(String[] args) {

		System.out.println("Enter Number ");
		Scanner scn = new Scanner(System.in);

		int n = scn.nextInt();
		int i = 1;
		int sum = 0;

		while (i <= n / 2) {
			if (n % i == 0) {
				sum = sum + i;
			}
			i++;
		}
		if (sum == n) {
			System.out.println("Perfect Number");
		} else {
			System.out.println("Not a Perfect Number ");
		}
	}
}
