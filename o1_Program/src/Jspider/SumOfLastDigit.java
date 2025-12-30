package Jspider;

import java.util.Scanner;

public class SumOfLastDigit {
	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);
		System.out.println("Enter A Num");
		int n = scn.nextInt();
		int sum = 0;

		while (n > 0) {
			sum += (n % 10);
			n = n / 10;
			if (n == 0 && sum > 9) {
				System.out.println(sum);
				n = sum;
				sum = 0;
			}
		}
		System.out.println(sum);
	}
}
