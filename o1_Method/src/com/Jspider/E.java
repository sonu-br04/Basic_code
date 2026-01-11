package com.Jspider;

public class E {
	public static void main(String[] args) {

		int i = 0;
		int j = 0;
		j = m1(++i) + m1(i++);
		System.out.println("i = " + i);
		System.out.println("j = " + j);
	}

	public static int m1(int a) {
		return a++;
	}
}
