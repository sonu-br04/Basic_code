package com.Youtube;

import java.util.Scanner;

public class SumOfTwoNumber {

	public static void main(String[] args) {

		Scanner scr = new Scanner(System.in);

		System.out.println("Enter frist number");
		int a = scr.nextInt();

		System.out.println("Enter Second Number");
		int b = scr.nextInt();

		int sum = a + b;

		System.out.println("Sum :" + sum);
	}
}
