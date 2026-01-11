package com.Method;

public class Demo3 {

	static int add(int a) { // static method name : add
							// parameter : int a
		return a + 5; // method body
	}

	public static void main(String[] args) {
		int result = add(10); // method call
		System.out.println(result);
	}
}
