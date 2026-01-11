package com.Method;

// StaticOrNonStatic  example 
public class Example {

	static void staticMethod() { // static method
		System.out.println("Static method");
	}

	void nonstaticmethod() { // non static method
		System.out.println("Non Static method");
	}

	public static void main(String[] args) {
		staticMethod(); // Static method call

		Example obj = new Example();
		obj.nonstaticmethod(); // non Static Method
	}
}
