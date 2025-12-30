package Jspider;

import java.util.Scanner;

public class Hcf {
	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);

		System.out.println("Enter First Num");
		int a = scn.nextInt();

		System.out.println("Enter Second Num");
		int b = scn.nextInt();

		int n = a < b ? a : b;
		int i = n;

		while (true) {
			if (a % n == 0 && b % n == 0)
				break;
			n--;
		}
		System.out.println(n);
	}

}
