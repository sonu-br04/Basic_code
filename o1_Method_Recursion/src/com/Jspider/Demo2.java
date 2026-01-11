package com.Jspider;

public class Demo2 {
	public static void main(String[] args) {

		m1(100);
	}

	public static void m1(int i) {
		if (i < 1)
			return;
		System.out.println(i);
		m1(i - 1);
	}
}
