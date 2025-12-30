package com.Var;

public class Test {

	static int i = 10;
	int j = 20;

	public static void main(String[] args) {

		int k = 30;
		System.out.println(Test.i); // static variable
		Test t = new Test(); // non static variable
		System.out.println(t.j);
		System.out.println(k); // local variable
	}
}
