package Jspider;

import java.util.Scanner;

public class SumOfDigit {
	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);
		System.out.println("Enter a Digit");
		int n = scn.nextInt();
		int sum = 0;

		while (n > 0) {
			sum += (n % 10);
			n = n / 10;

		}
		System.out.print(sum);
	}
}
