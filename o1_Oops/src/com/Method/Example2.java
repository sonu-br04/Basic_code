package com.Method;

// Method with parameter and without return type
public class Example2 {

	void greet(String name) {// Method with parameter no return type
		System.out.println("Hello " + name);
	}

	public static void main(String[] args) {
		Example2 obj = new Example2();
		obj.greet("Sonu"); // Calling the method
	}
}
