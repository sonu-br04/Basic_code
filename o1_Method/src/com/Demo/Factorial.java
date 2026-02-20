package com.Demo;

public class Factorial {

	public static int fact(int n) {
		int result = 1;

		for (int i = 1; i <= n; i++) {
			result = result * i;
		}
		return result;
	}

	public static void main(String[] args) {
		int n = 5;
		int result = fact(n);
		System.out.println("result " +result );
	}
}
