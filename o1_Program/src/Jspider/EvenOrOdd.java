package Jspider;

import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {
		System.out.println("Enter a Num");
		Scanner scn = new Scanner(System.in);
		int a = scn.nextInt();

		if (a % 2 == 0) {
			System.out.println("Even Number");
		} else {
			System.out.println("Odd Number");
		}
	}
}
