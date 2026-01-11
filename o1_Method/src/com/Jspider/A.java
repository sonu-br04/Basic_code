package com.Jspider;

public class A {
	public static void main(String[] args) {

		System.out.println("Main Starts");

		A.m1(); // Calling Static Method using class name ref

		A a1 = new A();
		a1.m2(); // calling non static Method using object ref
	}

	public static void m1() {
		System.out.println("Executing m1() ");

	}

	public void m2() {// non static method or instance method
		System.out.println("Executing m2()");

	}
}
