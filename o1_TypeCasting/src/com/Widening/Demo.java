package com.Widening;

public class Demo {
	public static void main(String[] args) {

		byte a = 10; // 1 byte
		int b = a; // 4 byte (Widening)
		System.out.println(a + " " + b); // 10 10

		char ch = 'A'; // 2 byte
		int n = ch; // 4 byte (Widening)
		System.out.println(ch + " " + n); // A 65

		int m = 5; // 4 byte
		double d = m; // 8 byte
		System.out.println(m + " " + d); // 5 5.0

		int k = 'a'; // (Widening)
		System.out.println(k); // 97

	}
}
