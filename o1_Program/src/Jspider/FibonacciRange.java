package Jspider;

import java.util.Scanner;

public class FibonacciRange {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Range");
		int l = scn.nextInt();
		int u = scn.nextInt();

		int a = 0;
		int b = 1;
		int c;

		while (a <= u) {
			if (a >= l)
				System.out.println(a + " ");
			c = a + b;
			a = b;
			b = c;
		}

	}
}
