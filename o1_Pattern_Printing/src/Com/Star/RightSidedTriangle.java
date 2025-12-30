package Com.Star;

import java.util.Scanner;

public class RightSidedTriangle {
	public static void main(String[] args) {

		System.out.println("Enter Range");
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j < i; j++) {
				System.out.print("  ");
			}
			for (int j = i; j <= n; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
