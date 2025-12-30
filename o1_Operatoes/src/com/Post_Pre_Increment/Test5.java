package com.Post_Pre_Increment;

public class Test5 {

	public static void main(String[] args) {

		int a = 0;
		++a; // a = ++a;
		++a; // a = ++a;
		a = a++;
		a = a++;

		System.out.println(a);
	}
}
