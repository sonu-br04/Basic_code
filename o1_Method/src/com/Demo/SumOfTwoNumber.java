package com.Demo;

public class SumOfTwoNumber {

	public static int sum(int a, int b) {
		int sum = a + b;
		return sum;
	}

	public static void main(String[] args) {
		int a = 10;
		int b = 20;

		int sum = sum(a, b);
		System.out.println(sum);
	}
}
