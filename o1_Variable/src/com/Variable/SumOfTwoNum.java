package com.Variable;

import java.util.Scanner;

public class SumOfTwoNum {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Frist Name ");
		int i = sc.nextInt();

		System.out.println("Enter Second Number ");
		int j = sc.nextInt();

		int sum = i + j;

		System.out.println("Result : " + sum);

		sc.close();

	}
}