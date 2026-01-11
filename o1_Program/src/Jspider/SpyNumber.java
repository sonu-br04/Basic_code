package Jspider;

import java.util.Scanner;

public class SpyNumber {
	public static void main(String[] args) {

		System.out.println("Enter a Number");
		Scanner scn = new Scanner(System.in);

		int n = scn.nextInt();
		int sum = 0;
		int prod = 1;

		while (n > 0) {
			int d = n % 10;
			sum = sum + d;
			prod = prod * d;
			n = n / 10;
		}
		if (sum == prod) {
			System.out.println("Spy Number");
		} else {
			System.out.println("Notn Spy Number");
		}

	}
}
