package com.Assignment_Operator;

public class Demo {

	public static void main(String[] args) {

		int a = 30;
		int b = 10;
		int c = 0;

		c = a + b;
		System.out.println(c);

		c += a;
		System.out.println(c);

		c -= a;
		System.out.println(c);

		c *= a;
		System.out.println(c);

		a = 20;
		c = 25;
		c /= a;
		System.out.println(c);

		a = 20;
		b = 25;
		c %= a;
		System.out.println("c %= a = " + c);
	}
}
