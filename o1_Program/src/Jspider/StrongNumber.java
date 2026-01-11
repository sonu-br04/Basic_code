package Jspider;

import java.util.Scanner;

public class StrongNumber {
	public static void main(String[] args) {

		System.out.println("Enter Number");
		Scanner scn = new Scanner(System.in);

		int n = scn.nextInt();
		int temp = n;
		int sum = 0;

		while (n > 0) {
			int d = n % 10;
			int fact = 1;
			for (int i = 1; i <= d; i++) {
				fact *= i;
			}
			sum += fact;
			n /= 10;
		}
		if (temp == sum) {
			System.out.println("Strong Number");
		} else {
			System.out.println("Not Strong Number");
		}

	}
}
