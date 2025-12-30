package Jspider;

import java.util.Scanner;

public class SnakePattern {
	public static void main(String[] args) {

		System.out.println("Enter Range");
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();

		for (int i = 1; i <= n; i++) {
			if (i % 2 != 0) {
				int x = ((i - 1) * n) + 1;
				for (int j = 1; j <= n; j++) {
					System.out.print(x + "\t");
					x++;
				}
			} else {
				int x = i * n;
				for (int j = 1; j <= n; j++) {
					System.out.print(x + "\t");
					x--;

				}
			}
			System.out.println();
		}
	}
}
