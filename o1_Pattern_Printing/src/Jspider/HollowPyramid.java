package Jspider;

import java.util.Scanner;

public class HollowPyramid {
	public static void main(String[] args) {

		System.out.println("Enter Range");
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();

		int spaces = n - 1;
		int stars = 1;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= spaces; j++) {
				System.out.print(" ");
			}
			for (int j = 1; j <= stars; j++) {
				if (j == 1 || j == stars || i == n) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
			spaces--;
			stars += 2;

		}

	}
}
