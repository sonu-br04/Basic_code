package com.Conditional_Statement;

import java.util.Scanner;

public class BiggestNum {
	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);

		System.out.println("Enter A Num");
		int a = scn.nextInt();

		System.out.println("Enter B Num");
		int b = scn.nextInt();

		if (a > b) {
			System.out.println("A is Biggest");
		} else if (a < b) {
			System.out.println("B is Biggest");
		} else {
			System.out.println("Both are Equal");
		}
	}
}
