package Jspider;

import java.util.Scanner;

public class Lcm {
	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);

		System.out.println("Enter First Number");
		int a = scn.nextInt();

		System.out.println("Enter Second Number");
		int b = scn.nextInt();

		int n = a > b ? a : b;
		int i = n;

		while (true) {
			if (n % a == 0 && n % b == 0)
				break;
			n += i;
		}
		System.out.println(n);

	}
}
