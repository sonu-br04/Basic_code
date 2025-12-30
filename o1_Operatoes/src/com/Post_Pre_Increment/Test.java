package com.Post_Pre_Increment;

public class Test {

	public static void main(String[] args) {

		int a = 0;
		int b;
		b = a++ + 2;

		System.out.println(a); // 1
		System.out.println(b); // 2
	}
}
