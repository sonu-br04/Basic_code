package com.Jspider;

public class PrimeNumber {
	public static void main(String[] args) {

		int a = 1;
		int b = 50;
		for (int i = a; i <= b; i++) {
			if (isPrime(i))
				System.out.print(i + " ");
		}
	}

	public static boolean isPrime(int n) {
		if (n <= 1)
			return false;
		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0)
				return false;
		}
		return true;
	}
}
