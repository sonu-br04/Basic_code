package com.Var;

public class StaticVariable {
	static int j = 20; // static variable

	public static void main(String[] args) {
		int i = 10;
		System.out.println(i); // 10
		System.out.println(j); // 20
		System.out.println(StaticVariable.j); // 20
	}
}
