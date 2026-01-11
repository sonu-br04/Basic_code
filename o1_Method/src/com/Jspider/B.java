package com.Jspider;

public class B {
	public static void main(String[] args) {

		m1();
		int i = m1();
		System.out.println("i = " + i);

		int j = m1() * 3;
		System.out.println("j =" + j);

		System.out.println(m1());

		if (m1() == 0) {
			System.out.println("if Executed");
		} else {
			System.out.println("else Executed");
		}
	}

	public static int m1() {
		System.out.println("executing m1");
		return 10;
	}

}
