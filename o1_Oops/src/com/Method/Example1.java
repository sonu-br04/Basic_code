package com.Method;

// method with parameter and with return type
public class Example1 {
	// (add is a method name) (int is return type)
	static int add(int a, int b) { // int a and int b is a parameter
		return a + b; //
	}

	public static void main(String[] args) {
		int result = add(5, 10);
		System.out.println(result);
	}

}
