package Jspider;

import java.util.Scanner;

public class Demo2 {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Range ");
		int n = scn.nextInt();

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n; j++) {
				System.out.println(i + " " + j);
				if (i % 3 == 0)
					break;
			}
			if (i % 3 == 0)
				break;
		}
	}
}
