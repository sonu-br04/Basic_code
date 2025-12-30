package Jspider;

import java.util.Scanner;

public class Fibonacci {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter A Number");
		int n = scn.nextInt();

		int a = 0;
		int b = 1;
		int c;

		for (int i = 1; i <= n; i++) {
			// for( ; a<= n; ) {
			System.out.println(a + " ");
			c = a + b;
			a = b;
			b = c;

		}
	}
}
