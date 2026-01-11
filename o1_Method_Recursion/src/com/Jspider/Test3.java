package com.Jspider;

public class Test3 {

	public static void main(String[] args) {
		m1(1);
	}

	public static void m1(int i) {

		if (i > 2)
			return;

		System.out.println(i);
		m1(i + 1);
		System.out.println(i);
		m1(i + 1);
		System.out.println(i);

	}
}
