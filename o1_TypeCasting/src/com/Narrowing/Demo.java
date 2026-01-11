package com.Narrowing;

public class Demo {

	public static void main(String[] args) {

		int a = 10; // 4 byte
		byte b = (byte) a;
		System.out.println(a + " " + b); // 10 10 (Narrowing)

		double d = 5.5; // 8 byte
		int n = (int) d; // 4 byte
		System.out.println(d + "  " + n); // 5.5 5 (Narrowing)

		int k = 98; // 4 byte
		char ch = (char) k; // 2 byte
		System.out.println(k + " " + ch); // 98 b ( Narrowing)

		int m = (int) Math.pow(5, 3); // (Narrowing)
		System.out.println(m);
	}

}
