package com.Post_Pre_Increment;

public class Test4 {

	public static void main(String[] args) {

		int a = 0;
		int b = 0;
		b = a++ + ++a;

		System.out.println(a);
		System.out.println(b);
	}
}
