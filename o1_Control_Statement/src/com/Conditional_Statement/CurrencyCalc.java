package com.Conditional_Statement;

import java.util.Scanner;

public class CurrencyCalc {
	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Ammount in multiple of of 100");
		int a = scn.nextInt();

		if (a >= 2000) {
			System.out.println("2000 X " + (a / 2000));
			a = a % 2000;
		}
		if (a >= 500) {
			System.out.println("500 X " + (a / 500));
			a = a % 500;
		}
		if (a >= 200) {
			System.out.println("200 X " + (a / 200));
			a = a % 200;
		}
		if (a >= 100) {
			System.out.println("100 X " + (a / 100));
			a = a % 100;
		}
		if (a >= 50) {
			System.out.println("50 X " + (a / 50));
			a = a % 50;
		}
		if (a >= 20) {
			System.out.println("20 X " + (a / 20));
			a = a % 20;
		}
		if (a >= 10) {
			System.out.println("10 X " + (a / 10));
			a = a % 10;
		}
		if (a >= 5) {
			System.out.println("5 X " + (a / 5));
			a = a % 5;
		}
		if (a >= 2) {
			System.out.println("2 X " + (a / 2));
			a = a % 2;
		}
		if (a >= 1) {
			System.out.println("1 X " + (a / 1));
		}
	}

}
