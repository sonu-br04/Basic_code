package com.Demo;

public class Demo {
	public static void main(String[] args) {

		m1(5);
		m1(9.5);
		m1(3.4f);
		m1('A');
		m1(3.3 + 1);

		System.out.println((char)m2());
	}

	public static void m1(double d) {
		System.out.println("m1 (double d) : " + d);
	}

	public static int m2() {
		return 'B';

	}
}
